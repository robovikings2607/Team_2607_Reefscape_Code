// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands.scoring;

import edu.wpi.first.wpilibj2.command.ParallelCommandGroup;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.WaitCommand;
import frc.robot.RobotContainer;
import frc.robot.commands.drivetrain.GoToScoringPosition;
import frc.robot.commands.intake.baseCommands.SetIntakeSpeed;
import frc.robot.commands.intake.compCommands.IntakeScoringCommand;

// NOTE:  Consider using this command inline, rather than writing a subclass.  For more
// information, see:
// https://docs.wpilib.org/en/stable/docs/software/commandbased/convenience-features.html
public class FullScoringSequence extends ParallelCommandGroup {
  /** Creates a new FullScoringSequence. */
  RobotContainer robot;
  boolean side;

  public FullScoringSequence(RobotContainer robot, boolean side) {
    // Add your commands in the addCommands() call, e.g.
    // addCommands(new FooCommand(), new BarCommand());
    addCommands(
      new RealScoringCommand(robot),
      new SequentialCommandGroup(
        new WaitCommand(0.1),
        new GoToScoringPosition(robot, side)
      )
        /*     new WaitCommand(1.0),
      new SetIntakeSpeed(robot, 0.65)  */
    );
  }
}
