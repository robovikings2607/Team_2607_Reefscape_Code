// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands.scoring;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.RobotContainer;
import frc.robot.Constants.ElevatorAndArmMode;
import frc.robot.Constants.ScoringPresets;
import frc.robot.commands.algae.grabAlgaeFromCoralReef;
import frc.robot.subsystems.ArmSubsystem;
import frc.robot.subsystems.ElevatorSubsystem;
import frc.robot.subsystems.IntakeSubsystem;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class RealScoringCommand extends Command {
  /** Creates a new RealScoringCommand. */
  RobotContainer m_robot;
  ArmSubsystem m_arm;
  ElevatorSubsystem m_elevator;
  IntakeSubsystem m_intake;
  ScoringPresets preset;
  Command ScoringCommand;
  ElevatorAndArmMode mode;

  public RealScoringCommand(RobotContainer robot) {
    // Use addRequirements() here to declare subsystem dependencies.
    m_robot = robot;
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    preset = m_robot.getScoringPreset();
    mode = m_robot.getMode();
    
    if(mode.equals(ElevatorAndArmMode.CORAL)){
       ScoringCommand = new ElevatorAndArmScorePos(m_robot, preset, true);
    }
    if(mode.equals(ElevatorAndArmMode.ALGAE_HIGH)){
      ScoringCommand = new grabAlgaeFromCoralReef(m_robot, ScoringPresets.ALGAE_HIGH);
    }    
    if(mode.equals(ElevatorAndArmMode.ALGAE_LOW)){
      ScoringCommand = new grabAlgaeFromCoralReef(m_robot, ScoringPresets.ALGAE_LOW);
    }
    ScoringCommand.schedule();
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
