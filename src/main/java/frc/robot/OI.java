package frc.robot;

import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.XboxController.Button;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import edu.wpi.first.wpilibj2.command.button.POVButton;
import frc.robot.utilities.AxisButton;

public class OI {
  public final XboxController controller;
  public final JoystickButton buttonA, buttonB, buttonY, buttonX, startButton, screenShotButton,
                              backButton, rightBumper, leftBumper, rightStick, leftStick;
  public final POVButton povNorth, povEast, povSouth, povWest;
  public AxisButton rightTriggerButton, leftTriggerButton;
  
  public OI(int constant){
    controller = new XboxController(constant);
    // init buttons
    buttonA = new JoystickButton(controller, Button.kA.value);
    buttonB = new JoystickButton(controller, Button.kB.value);
    buttonX = new JoystickButton(controller, Button.kX.value);
    buttonY = new JoystickButton(controller, Button.kY.value);
    //
    startButton = new JoystickButton(controller, Button.kStart.value);
    backButton = new JoystickButton(controller, Button.kBack.value);
    screenShotButton = new JoystickButton(controller, 11);
    //
    povNorth = new POVButton(controller, 0);
    povEast = new POVButton(controller, 90);
    povSouth = new POVButton(controller, 180);
    povWest = new POVButton(controller, 270);
    //
    rightBumper = new JoystickButton(controller, Button.kRightBumper.value);
    leftBumper = new JoystickButton(controller, Button.kLeftBumper.value);
    //
    rightStick = new JoystickButton(controller, Button.kRightStick.value);
    leftStick = new JoystickButton(controller, Button.kLeftBumper.value);
    //
    rightTriggerButton = new AxisButton(controller, 3, .5);
    leftTriggerButton = new AxisButton(controller, 2, .5);
  }
}
