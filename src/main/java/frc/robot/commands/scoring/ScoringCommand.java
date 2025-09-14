// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands.scoring;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.RobotContainer;
import frc.robot.Constants.ScoringPresets;
import frc.robot.Constants.IntakeConstants.sensorLocation;
import frc.robot.commands.intake.baseCommands.DoesNotHavePiece;
import frc.robot.commands.intake.baseCommands.HasPiece;
import frc.robot.subsystems.IntakeSubsystem;

// NOTE:  Consider using this command inline, rather than writing a subclass.  For more
// information, see:
// https://docs.wpilib.org/en/stable/docs/software/commandbased/convenience-features.html
public class ScoringCommand extends SequentialCommandGroup{
  /** Creates a new ScoringCommand. */
  RobotContainer m_robot;
  IntakeSubsystem intake;

  public ScoringCommand(RobotContainer robot , ScoringPresets preset) {
    // Add your commands in the addCommands() call, e.g.
    // addCommands(new FooCommand(), new BarCommand());
    intake = robot.intake;

    addCommands(
        new HasPiece(robot, sensorLocation.FRONT),
        new DoesNotHavePiece(robot, sensorLocation.BACK),
        new ElevatorAndArmScorePos(robot, preset, true)
    );
  }
}
