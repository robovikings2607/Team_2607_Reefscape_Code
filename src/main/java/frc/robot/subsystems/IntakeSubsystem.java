// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import au.grapplerobotics.LaserCan;
import au.grapplerobotics.interfaces.LaserCanInterface.Measurement;
import edu.wpi.first.wpilibj.GenericHID;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.Constants.IntakeConstants;
import frc.robot.Constants.IntakeConstants.sensorLocation;
import frc.robot.RobotContainer;

import com.ctre.phoenix6.configs.CurrentLimitsConfigs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.NeutralModeValue;

import com.ctre.phoenix6.hardware.TalonFX;

public class IntakeSubsystem extends SubsystemBase {

private TalonFX intakeMotor;
private TalonFXConfiguration m_configs;
private CurrentLimitsConfigs m_currentConfigs;

private boolean isRunning = false;
private boolean isPieceIn = false;
public LaserCan intakeFrontSensor;
public LaserCan intakBackeSensor;
private Measurement frontSensorMeasurement, backSensorMeasurement;
private int frontSensorDistance, backSensorDistance;
private boolean answer;
private int rumbleTimeCount = 50;
private boolean rumbleOn = false;
private RobotContainer robot;

  /** Creates a new Intake. */
  public IntakeSubsystem(RobotContainer robot) {
   intakeMotor = new TalonFX(Constants.IntakeConstants.INTAKE_MOTOR_ID);

    // Set the configuration of the motor
    m_configs = new TalonFXConfiguration();
    m_currentConfigs = m_configs.CurrentLimits;
    m_currentConfigs.StatorCurrentLimit = 50;  // TO-DO: change the current limit. Stator current limit
    m_currentConfigs.StatorCurrentLimitEnable = true; // Start with stator limits on
    intakeMotor.getConfigurator().apply(m_configs);

    intakeMotor.setNeutralMode(NeutralModeValue.Brake);
    intakeMotor.setInverted(true);

/*    
   // Consider this to use the Phoenix 6 framework
   TalonFXConfiguration config = new TalonFXConfiguration();
   config.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive; // Choose this one
   config.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;        // or this one.
   config.MotorOutput.NeutralMode = NeutralModeValue.Brake;
   intakeMotor.getConfigurator().apply(config);

 */

   intakeFrontSensor = new LaserCan(Constants.IntakeConstants.INTAKE_FRONT_SENSOR_ID);
   intakBackeSensor = new LaserCan(Constants.IntakeConstants.INTAKE_BACK_SENSOR_ID);
   this.robot = robot;
/*   try {
    intakeSensor.setTimingBudget(TimingBudget.TIMING_BUDGET_20MS);
  } catch (ConfigurationFailedException e) {
    DataLogManager.log("Failed to configure laserCAN timing");
  } */
   isPieceIn = false;

  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    // SmartDashboard.putBoolean("Intake Running", isRunning);

    //update the status of the intake
    /* if (intakeSensor.getMeasurement().distance_mm > Constants.IntakeConstants.TRIGGER_DISTANCE) {
     isPieceIn = false;
    } 
    else{
      isPieceIn = true;
      stopIntake();
    } */
    frontSensorMeasurement = intakeFrontSensor.getMeasurement();
    if ( frontSensorMeasurement != null )
    {
      frontSensorDistance = frontSensorMeasurement.distance_mm;
      SmartDashboard.putNumber("Intake/FrontLaserCan", frontSensorDistance);
    }

    SmartDashboard.putBoolean("Intake/FrontHasPiece", hasPiece(sensorLocation.FRONT));    
    
    backSensorMeasurement = intakBackeSensor.getMeasurement();
    if ( backSensorMeasurement != null )
    {
      backSensorDistance = backSensorMeasurement.distance_mm;
      SmartDashboard.putNumber("Intake/BackLaserCan", backSensorDistance);
    }

    SmartDashboard.putBoolean("Intake/BacktHasPiece", hasPiece(sensorLocation.BACK));


//    SmartDashboard.putNumber("KrakenTicks", intakeMotor.getPosition().getValueAsDouble());
//    SmartDashboard.putNumber("MotorCurrent", intakeMotor.getStatorCurrent().getValueAsDouble());

    if(hasPiece(sensorLocation.FRONT) && doesNotHavePiece(sensorLocation.BACK)){
      if(rumbleOn) {
        if( rumbleTimeCount< 0) {
          robot.driverController.controller.setRumble(GenericHID.RumbleType.kBothRumble, 0);
        }
        else {
          rumbleTimeCount--;
        }
      }
      else {
        robot.driverController.controller.setRumble(GenericHID.RumbleType.kBothRumble, 1);
        rumbleTimeCount = 25;
        rumbleOn = true;         
      }
    }
    else{
      rumbleOn = false;
    } 
  }

  public void runIntake(){
    intakeMotor.set(0.35);
    isRunning = true;
  }
  
  //public void IntakeIn(){

 //  if (intakeSensor.getMeasurement().distance_mm)

  public void reverseIntake(){
    intakeMotor.set(-0.35);
    isRunning = true;
  }

  public double getIntakeSpeed() {
    return intakeMotor.getRotorVelocity().getValueAsDouble();   // Intake angular velocity in rotations per second.
  }

  public void setIntakeSpeed(double motorSpeed){
  intakeMotor.set(motorSpeed); 
  isRunning = true;
  }

public void stopIntake(){
  intakeMotor.set(0.0);
  isRunning = false;
  }

  public boolean isIntakeRunning(){
    return isRunning;
  }
  
  public boolean isPieceInIntake(){
    return isPieceIn;
  }

  public boolean hasPiece(sensorLocation whichSensor){

    answer = false;
    if(whichSensor == sensorLocation.FRONT) {
      answer = (frontSensorDistance < IntakeConstants.IntakeSensorTriggerDistanceMm);
    }
    else if(whichSensor == Constants.IntakeConstants.sensorLocation.BACK) {
      answer = (backSensorDistance < IntakeConstants.IntakeSensorTriggerDistanceMm);
    }
    else {
      answer = false;
    }

    return answer;
  }


  public boolean doesNotHavePiece(sensorLocation whichSensor){
    answer = true;

    if(whichSensor == sensorLocation.FRONT) {
      answer = (frontSensorDistance > IntakeConstants.IntakeSensorTriggerDistanceMm);
    }
    else if(whichSensor == sensorLocation.BACK) {
      answer = (backSensorDistance > IntakeConstants.IntakeSensorTriggerDistanceMm);
    }
    else {
      answer = true;
    }

    return answer;
  }
 
  public double getIntakeCurrent(){
    return intakeMotor.getStatorCurrent().getValueAsDouble();
  }  

  public void setIntakePosition(double position){
    intakeMotor.setPosition(position);
  }
}