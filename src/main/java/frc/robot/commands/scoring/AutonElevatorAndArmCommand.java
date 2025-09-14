// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands.scoring;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.RobotContainer;
import frc.robot.Constants.ArmConstants;
import frc.robot.Constants.ElevatorConstants;
import frc.robot.Constants.ScoringPresets;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class AutonElevatorAndArmCommand extends Command {
  /** Creates a new ElevatorAndArmMove. */

  private RobotContainer m_robot;
  ScoringPresets m_preset;
  private double armCurrentPos, elevatorCurrentPos;
  private double armGoal, elevatorGoal;
  private boolean armMoving, elevatorMoving;
  private boolean isDone;
  private boolean isElevatorMovingUp;
  private boolean m_isCoral;

  public AutonElevatorAndArmCommand(RobotContainer robot, ScoringPresets preset, boolean isCoral) {
    m_robot = robot;
    m_preset = preset;
    m_isCoral = isCoral;
    // Use addRequirements() here to declare subsystem dependencies.
    addRequirements(m_robot.elevator);
    addRequirements(m_robot.arm);
    // addRequirements(m_robot.intake);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    elevatorCurrentPos = m_robot.elevator.getElevatorPos();
    PresetsToPosisions(m_preset);  // Sets the goal positions for the elevator and the arm.

    if(elevatorCurrentPos < elevatorGoal) {
      isElevatorMovingUp = true;
    }
    else
    {
      isElevatorMovingUp = false;
    }

    elevatorMoving = false;
    armMoving = false;
    isDone = false;

  }

  /* private void intakeDefault(){
    if(m_robot.elevator.getElevatorPos() > 1.0){
      return;
    }
    
    if(m_robot.intake.hasPiece(m_robot.intake.intakBackeSensor) && m_robot.intake.doesNotHavePiece(m_robot.intake.intakeFrontSensor))
    {
      m_robot.intake.setIntakeSpeed(0.5);
    }

    if(m_robot.intake.hasPiece(m_robot.intake.intakBackeSensor) && m_robot.intake.hasPiece(m_robot.intake.intakeFrontSensor)) {
      m_robot.intake.setIntakeSpeed(0.15);
    }

    if(m_robot.intake.doesNotHavePiece(m_robot.intake.intakBackeSensor))
    {
      m_robot.intake.setIntakeSpeed(0.0);
    }
  } */

  private void PresetsToPosisions(ScoringPresets spreset) {
    elevatorGoal = -1;
    armGoal = -1;

  switch (spreset){

    case STOW:
      elevatorGoal = ElevatorConstants.ELEVATOR_STOW_POSITION;
      armGoal = ArmConstants.ARM_STOW_POSE;
      break;

    case ALGAE_LOW:
      elevatorGoal = ElevatorConstants.ELEVATOR_ALGAE_LOW_POSITION;
      armGoal = ArmConstants.ARM_LOW_ALGAE_POSE;
      break;

    case ALGAE_HIGH:
    elevatorGoal = ElevatorConstants.ELEVATOR_ALGAE_HIGH_POSITION;
    armGoal = ArmConstants.ARM_HIGH_ALGAE_POSE;
    break;

    case L1:
      elevatorGoal = ElevatorConstants.ELEVATOR_L1_POSITION;
      armGoal = ArmConstants.ARM_STOW_POSE;
      break;
    
    case L2:
      elevatorGoal = ElevatorConstants.ELEVATOR_L2_POSITION;
      armGoal = ArmConstants.ARM_SCORE_POSE;
      break;
    
    case L3:
      elevatorGoal = ElevatorConstants.ELEVATOR_L3_POSITION;
      armGoal = ArmConstants.ARM_SCORE_POSE;
      break;
    
    case L4:
      elevatorGoal = ElevatorConstants.ELEVATOR_L4_POSITION;
      armGoal = ArmConstants.ARM_SCORE_POSE;
      break;

    default:
      elevatorGoal = ElevatorConstants.ELEVATOR_STOW_POSITION;
      armGoal = ArmConstants.ARM_STOW_POSE;
      break;
  }

  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {

    // intakeDefault();

/*     if(m_isCoral){
      if(m_robot.intake.hasPiece(m_robot.intake.intakBackeSensor) || 
        m_robot.intake.doesNotHavePiece(m_robot.intake.intakeFrontSensor)){
        return;
      }
    } */

    if (isElevatorMovingUp) 
    {
      if (!armMoving) // Check if arm must move first
      { 
        m_robot.arm.setGoal(armGoal); // Move the arm first
        armMoving = true;
      }
      
      if (m_robot.arm.armAtGoal()) 
      {
        m_robot.elevator.setGoal(elevatorGoal);
        elevatorMoving = true;
      } 
    }
      
    else // Elevator is moving down
    {
        if (!elevatorMoving) // Check if arm must move first
        { 
          m_robot.elevator.setGoal(elevatorGoal); // Move the arm first
          elevatorMoving = true;
        }
        
        if (m_robot.elevator.atGoal()) 
        {
          m_robot.arm.setGoal(armGoal);
          armMoving = true;
        } 
    }

    if(m_robot.elevator.atGoal() && m_robot.arm.armAtGoal())
    {
      isDone = true;
    }
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {}

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return isDone;
  }
}
