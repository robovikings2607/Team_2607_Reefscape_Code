// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkBaseConfigAccessor;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import edu.wpi.first.wpilibj.Encoder;
import edu.wpi.first.wpilibj.Servo;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.RobotContainer;

public class ClimberSubsystem extends SubsystemBase {
  /** Creates a new ClimberSubsystem. */
  private SparkMax climberMotor;
  private boolean isRunning, goingUp, goingDown;
  private Servo funnelServos;
  private RelativeEncoder climberEncoder;

  public ClimberSubsystem(RobotContainer robot) {
    climberMotor = new SparkMax(Constants.ClimberConstants.CLIMBER_MOTOR_ID, MotorType.kBrushless);
    funnelServos = new Servo(1);
    climberEncoder = climberMotor.getEncoder();

    SparkMaxConfig config = new SparkMaxConfig();
    config.idleMode(IdleMode.kBrake);

    climberMotor.configure(config,ResetMode.kResetSafeParameters,PersistMode.kPersistParameters);

    isRunning = false;

    // climberEncoder.setPosition(0.0);
    funnelServos.setAngle(85);
  }

  public void runClimber(){
    climberMotor.set(Constants.ClimberConstants.CLIMBER_SPEED);
    //funnelServo.setAngle(90);
    isRunning = true;
    goingDown = true;
    goingUp = false;
  }

  public void stopClimber(){
    climberMotor.set(0.0);
    isRunning = false;
  }

  public void reverseClimber(){
    climberMotor.set(-Constants.ClimberConstants.CLIMBER_SPEED);
    isRunning = true;
    goingUp = true;
    goingDown = false;
  }

  public void setClimberSpeed(double speed){
    climberMotor.set(speed);
    isRunning = true;
  }

  public void moveServos(){
    funnelServos.setAngle(20.0);
  }

  public boolean isClimberRunning(){
    return isRunning;
  }

  public double getClimberPosition(){
    return climberEncoder.getPosition();
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    SmartDashboard.putBoolean("Climber/Running", isRunning);
    SmartDashboard.putNumber("Climber/Position", climberEncoder.getPosition());

    if(goingDown && getClimberPosition() < -27.0 ||
       goingUp && getClimberPosition() > 230.0){
      climberMotor.stopMotor();
    }
  }
}
//
