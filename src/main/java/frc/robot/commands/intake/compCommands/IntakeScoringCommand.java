// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands.intake.compCommands;

import com.ctre.phoenix6.signals.RobotEnableValue;
import com.pathplanner.lib.config.RobotConfig;

import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.RobotContainer;
import frc.robot.Constants.IntakeConstants.sensorLocation;
import frc.robot.subsystems.IntakeSubsystem;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class IntakeScoringCommand extends Command {
  /** Creates a new IntakeScoringCommand. */
  RobotContainer m_robot;
  IntakeSubsystem m_intake;
  boolean isDone;
  Timer timer = new Timer();

  public IntakeScoringCommand(RobotContainer robot) {
    // Use addRequirements() here to declare subsystem dependencies.
    m_robot = robot;
    m_intake = m_robot.intake;
    addRequirements(m_intake);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    m_intake.setIntakeSpeed(1.0);

    timer.reset();
    timer.start();
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    m_intake.stopIntake();
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return timer.get() > 0.4 && m_intake.doesNotHavePiece(sensorLocation.FRONT);
  }
}