// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands.scoring;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.WaitCommand;
import frc.robot.RobotContainer;
import frc.robot.Constants.ScoringPresets;
import frc.robot.commands.arm.ArmThreshold;
import frc.robot.commands.arm.SetArmPose;
import frc.robot.commands.elevator.SetElevatorPose;

// NOTE:  Consider using this command inline, rather than writing a subclass.  For more
// information, see:
// https://docs.wpilib.org/en/stable/docs/software/commandbased/convenience-features.html
public class ReturningCommand extends SequentialCommandGroup{
  /** Creates a new ScoringCommand. */
  RobotContainer m_robot;

  public ReturningCommand(RobotContainer robot , ScoringPresets preset) {
    // Add your commands in the addCommands() call, e.g.
    // addCommands(new FooCommand(), new BarCommand());
    addCommands(
        new IsStowing(robot, true),
        new SetElevatorPose(robot, preset),
        new WaitCommand(0.75),
        new SetArmPose(robot, preset),
        new IsStowing(robot, false)
    );
  }
}
