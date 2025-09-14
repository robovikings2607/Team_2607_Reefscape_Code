// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands.algae;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants;
import frc.robot.RobotContainer;
import frc.robot.Constants.ScoringPresets;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class pullAlgaeFromReef extends Command {

  private RobotContainer m_robot;
  private ScoringPresets m_preset;
  private double armGoal, elevatorGoal;

  /** Creates a new pullAlgaeFromReef. */
  public pullAlgaeFromReef(RobotContainer robot, ScoringPresets preset) {
    m_robot = robot;
    m_preset = preset;
    // Use addRequirements() here to declare subsystem dependencies.
    addRequirements(m_robot.arm);
    addRequirements(m_robot.elevator);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    armGoal = Constants.ArmConstants.ARM_SCORE_POSE;

    if (m_preset == Constants.ScoringPresets.ALGAE_HIGH) {
      elevatorGoal = Constants.ElevatorConstants.ELEVATOR_ALGAE_HIGH_POSITION + 0.01;
    }
    else if(m_preset == Constants.ScoringPresets.ALGAE_LOW) {
      elevatorGoal = Constants.ElevatorConstants.ELEVATOR_ALGAE_LOW_POSITION + 0.01;
    }
    else {
      elevatorGoal = m_robot.elevator.getElevatorPos();
    }

    m_robot.arm.setGoal(armGoal);
    m_robot.elevator.setGoal(elevatorGoal);
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {}

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return (m_robot.arm.armAtGoal() && m_robot.elevator.atGoal());
  }
}
