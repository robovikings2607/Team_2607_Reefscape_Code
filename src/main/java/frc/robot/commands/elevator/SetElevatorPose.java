// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands.elevator;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.RobotContainer;
import frc.robot.Constants.ElevatorConstants;
import frc.robot.Constants.ScoringPresets;
import frc.robot.subsystems.ElevatorSubsystem;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class SetElevatorPose extends Command {
  /** Creates a new ElevatorToStow. */
  ElevatorSubsystem m_elevator;
  RobotContainer m_robot;
  ScoringPresets set;
  double elevatorGoal;

  public SetElevatorPose(RobotContainer robot , ScoringPresets preset) {
    // Use addRequirements() here to declare subsystem dependencies.
    m_robot = robot;
    m_elevator = m_robot.elevator;
    set = preset;
    addRequirements(m_elevator);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {

    switch (set){

      case STOW:
        elevatorGoal = ElevatorConstants.ELEVATOR_STOW_POSITION;
        break;

      case ALGAE_LOW:
        elevatorGoal = ElevatorConstants.ELEVATOR_ALGAE_LOW_POSITION;
        break;

        case ALGAE_HIGH:
        elevatorGoal = ElevatorConstants.ELEVATOR_ALGAE_HIGH_POSITION;
        break;

      case L1:
        elevatorGoal = ElevatorConstants.ELEVATOR_L1_POSITION;
        break;
      
      case L2:
        elevatorGoal = ElevatorConstants.ELEVATOR_L2_POSITION;
        break;
      
      case L3:
        elevatorGoal = ElevatorConstants.ELEVATOR_L3_POSITION;
        break;
      
      case L4:
        elevatorGoal = ElevatorConstants.ELEVATOR_L4_POSITION;
        break;

      default:
        elevatorGoal = ElevatorConstants.ELEVATOR_STOW_POSITION;
        break;
    }

    // Set the elevator position and move the elevator
    m_elevator.setGoal(elevatorGoal);
    System.out.println(elevatorGoal);
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {}

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {}

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return true;
  }
}
