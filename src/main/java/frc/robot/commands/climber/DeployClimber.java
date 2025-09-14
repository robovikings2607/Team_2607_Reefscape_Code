// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands.climber;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.RobotContainer;
import frc.robot.commands.climber.baseCommands.MoveServos;
import frc.robot.commands.climber.baseCommands.ReverseClimber;
import frc.robot.commands.climber.baseCommands.RunClimber;

// NOTE:  Consider using this command inline, rather than writing a subclass.  For more
// information, see:
// https://docs.wpilib.org/en/stable/docs/software/commandbased/convenience-features.html
public class DeployClimber extends SequentialCommandGroup {
  /** Creates a new DeployClimber. */
  public DeployClimber(RobotContainer robot) {
    // Add your commands in the addCommands() call, e.g.
    // addCommands(new FooCommand(), new BarCommand());
    addCommands(
      new MoveServos(robot),
      new ReverseClimber(robot)
    );
  }
}
