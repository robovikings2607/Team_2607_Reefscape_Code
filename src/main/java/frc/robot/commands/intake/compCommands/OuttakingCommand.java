// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands.intake.compCommands;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.RobotContainer;
import frc.robot.Constants.IntakeConstants.sensorLocation;
import frc.robot.commands.intake.baseCommands.DoesNotHavePiece;
import frc.robot.commands.intake.baseCommands.HasPiece;
import frc.robot.commands.intake.baseCommands.ReverseIntake;
import frc.robot.commands.intake.baseCommands.StopIntake;
import frc.robot.subsystems.IntakeSubsystem;

// NOTE:  Consider using this command inline, rather than writing a subclass.  For more
// information, see:
// https://docs.wpilib.org/en/stable/docs/software/commandbased/convenience-features.html
public class OuttakingCommand extends SequentialCommandGroup {
  /** Creates a new OuttakingCommand. */
  RobotContainer robot;
  IntakeSubsystem intake; 

  public OuttakingCommand(RobotContainer robot, IntakeSubsystem intake) {
    // Add your commands in the addCommands() call, e.g.
    // addCommands(new FooCommand(), new BarCommand());
    addCommands(
      new ReverseIntake(robot),
      new HasPiece(robot, sensorLocation.BACK),
      new DoesNotHavePiece(robot, sensorLocation.BACK),
      new StopIntake(robot)
    );
  }
}
