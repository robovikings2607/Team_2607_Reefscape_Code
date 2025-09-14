// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands.scoring;

import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.WaitCommand;
import frc.robot.RobotContainer;
import frc.robot.Constants.ScoringPresets;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class LevelDynamicWait extends Command {
  /** Creates a new LevelDynamicWait. */
  RobotContainer m_robot;
  Timer timer;
  ScoringPresets preset;
  double waitTime;

  public LevelDynamicWait(RobotContainer robot) {
    // Use addRequirements() here to declare subsystem dependencies.
    m_robot = robot;

  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    preset = m_robot.getScoringPreset();

    switch (preset) {
      case L2:
        waitTime = 0.1;
        break;

      case L3:
        waitTime = 0.25;
        break;

      case L4:
        waitTime = 0.5;
        break;
    
      default:
        waitTime = 0.5;
        break;
    }

    timer.reset();
    timer.start();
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
    return timer.get() > waitTime;
  }
}
