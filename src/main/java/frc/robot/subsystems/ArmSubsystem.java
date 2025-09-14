// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.AbsoluteEncoder;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.math.controller.ProfiledPIDController;
import edu.wpi.first.math.trajectory.TrapezoidProfile.Constraints;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.RobotContainer;
import frc.robot.Constants.ArmConstants;

public class ArmSubsystem extends SubsystemBase {
  /** Creates a new ArmSubsystem. */
  public SparkMax armMotor;
  private AbsoluteEncoder armEncoder;
  private ProfiledPIDController armPIDController;
  private RobotContainer m_robot;
  public double armPose = ArmConstants.ARM_STOW_POSE;

  public ArmSubsystem(RobotContainer robot) {
    m_robot = robot;

    armMotor = new SparkMax(Constants.ArmConstants.ARM_MOTOR_ID, MotorType.kBrushless);
    armEncoder = armMotor.getAbsoluteEncoder();

    final var profileConstraints = new Constraints(6, 120);

    armPIDController = new ProfiledPIDController(
      Constants.ArmConstants.ARM_P, 
      Constants.ArmConstants.ARM_I,
      Constants.ArmConstants.ARM_D, 
      profileConstraints);

      setGoal(armPose);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    double output = armPIDController.calculate(armEncoder.getPosition());
    armMotor.set(output);

    SmartDashboard.putBoolean("Arm/atGoal", armAtGoal());
    SmartDashboard.putNumber("Arm/EncoderPosition", armEncoder.getPosition());
    SmartDashboard.putNumber("Arm/SetArmPose", armPose);

    if(armAtThreshold()){
      m_robot.safeToMove = true;
    }
  }

  public void setGoal(double goal){
    armPIDController.setGoal(goal);
  }

  public boolean armAtGoal(){
    return armPIDController.atGoal();
  }

  public double getArmPos() {
    return armEncoder.getPosition();
  }

  public boolean armAtThreshold(){
    return armEncoder.getPosition() < ArmConstants.ARM_THRESHOLD;
  }
}
