// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;

import com.ctre.phoenix6.configs.CurrentLimitsConfigs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.DynamicMotionMagicVoltage;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.MotionMagicVoltage;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.Robot;
import frc.robot.RobotContainer;
import frc.robot.Constants.ScoringPresets;
import frc.robot.commands.scoring.ReturningCommand;

public class ElevatorSubsystem extends SubsystemBase {
  /** Creates a new ElevatorSubsystem. */
  private TalonFX rightMasterMotor;
  private TalonFX leftSlaveMotor;

  TalonFXConfiguration m_configs;
  CurrentLimitsConfigs m_currentConfigs;

  private final MotionMagicVoltage m_MagicMotionrequest = new MotionMagicVoltage(0);

  private double m_currentGoal;

  public double rightPositionValue;
  public double leftPositionValue;

  public RobotContainer m_robot;

  public ScoringPresets preset;

  public ElevatorSubsystem(RobotContainer robot) {
    m_robot = robot;

    rightMasterMotor = new TalonFX(Constants.ElevatorConstants.RIGHT_ELEVATOR_MOTOR_ID, "drivetrain");
    leftSlaveMotor = new TalonFX(Constants.ElevatorConstants.LEFT_ELEVATOR_MOTOR_ID, "drivetrain");

    // Set the configuration of the motor
    m_configs = new TalonFXConfiguration();
    m_currentConfigs = m_configs.CurrentLimits;
    m_currentConfigs.StatorCurrentLimit = 50; // Stator current limit
    m_currentConfigs.StatorCurrentLimitEnable = true; // Start with stator limits on

    // set slot 0 gains
    var slot0Configs = m_configs.Slot0;
    slot0Configs.kG = 0.1; // Voltage output to overcome gravity without a coral
    slot0Configs.kS = 0.25; // Voltage output to overcome static friction
    slot0Configs.kV = 0.12; // A velocity target of 1 rps requires this voltage output.
    slot0Configs.kA = 0.01; // An acceleration of 1 rps/s requires this voltage output
    slot0Configs.kP = 4.8; // A position error of 2.5 rotations requires this voltage output
    slot0Configs.kI = 0; // no output for integrated error
    slot0Configs.kD = 0.11; // A velocity error of 1 rps requires this voltage output

    // set Motion Magic settings
    var motionMagicConfigs = m_configs.MotionMagic;
    motionMagicConfigs.MotionMagicCruiseVelocity = 400; // Target cruise velocity in revolutions per second (rps)
    motionMagicConfigs.MotionMagicAcceleration = 800; // Target acceleration in rps/sec
    motionMagicConfigs.MotionMagicJerk = 2000; // Target jerk in rps/s/s

    // Apply the configuration to the motors
    rightMasterMotor.getConfigurator().apply(m_configs);
    leftSlaveMotor.getConfigurator().apply(m_configs);

    rightMasterMotor.setNeutralMode(NeutralModeValue.Brake);
    leftSlaveMotor.setNeutralMode(NeutralModeValue.Brake);

    // Make the left motor a slave of the right motor. The last parameter indicates
    // whether the slave motor
    // direction will be inverted.
    leftSlaveMotor.setControl(new Follower(rightMasterMotor.getDeviceID(), false));

    setZero(); // Zero the elevator at the bottom.
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    rightPositionValue = rightMasterMotor.getPosition().getValueAsDouble();

    SmartDashboard.putNumber("rightMasterMotorPositionValue", rightPositionValue);
    SmartDashboard.putNumber("Current Goal", m_currentGoal);

    SmartDashboard.putBoolean("Elevator/AtGoal", atGoal());

    SmartDashboard.putNumber("Elevator/Amps", rightMasterMotor.getStatorCurrent().getValueAsDouble());

    SmartDashboard.putNumber("Elevator/Goal", m_currentGoal);

    SmartDashboard.putNumber("Elevator/Pose", rightPositionValue);

    DynamicMotionMagicVoltage dynamicMotionMagic = new DynamicMotionMagicVoltage(getGoal(), 400, 800, 4000);
    if(m_robot.getScoringPreset() == ScoringPresets.L3 &&
        !m_robot.isStowing
        ){
          dynamicMotionMagic.Velocity = 700;
          dynamicMotionMagic.Acceleration = 1400;
          dynamicMotionMagic.Jerk = 3500;
        }
      if(m_robot.getScoringPreset() == ScoringPresets.L2 &&
        !m_robot.isStowing
        ){
          dynamicMotionMagic.Velocity = 6400;
          dynamicMotionMagic.Acceleration = 12800;
          dynamicMotionMagic.Jerk = 5000;
        }
      
    else{
      dynamicMotionMagic.Velocity = 180;
      dynamicMotionMagic.Acceleration = 360;
      dynamicMotionMagic.Jerk = 1800;
    }
    
    rightMasterMotor.setControl(dynamicMotionMagic);
  }

  // Moves to elevator to a position "goal" rotations from zero (bottom of
  // elevator)
  public void setGoal(double goal) {
    rightMasterMotor.setControl(m_MagicMotionrequest.withPosition(goal));
    m_currentGoal = goal;
  }

  public boolean atGoal() {
    return (Math.abs(rightMasterMotor.getPosition().getValueAsDouble() - m_currentGoal) < 0.15); // TO-DO. Check if 0.1
                                                                                                // is good enough.
  }

  public double getElevatorPos() {
    return rightMasterMotor.getPosition().getValueAsDouble();
  }

  public double getGoal(){
    return m_currentGoal;
  }

  public void setZero() {

    // Run the motors slowly to lower the elevator.
    rightMasterMotor.setVoltage(-0.2);

    while (rightMasterMotor.getStatorCurrent().getValueAsDouble() < 10.0) {
      var angularVelocity = Math.abs(rightMasterMotor.getRotorVelocity().getValueAsDouble());
      if (angularVelocity < 0.1) { // Check if the motor stopped turning (end of travel)
        break; // If motor stopped running, then exit the loop.
      }
      System.out.println(
          "Setting the elevator to zero. Stator current: " + rightMasterMotor.getStatorCurrent().getValueAsDouble()
              + " Rotor Angular Velocity: " + rightMasterMotor.getRotorVelocity().getValueAsDouble());
    }

    rightMasterMotor.setVoltage(0.0);
    rightMasterMotor.setPosition(0.0); // TO-DO. May want to have this a little lower to avoid hitting the bottom hard
                                       // when goal is set to zero.
  }

}
