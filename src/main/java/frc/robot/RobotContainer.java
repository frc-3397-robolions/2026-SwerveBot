package frc.robot;

import frc.robot.Constants.OperatorConstants;
//import frc.robot.Constants.States.PositionState;
import frc.robot.Constants.ButtonMap;
//import frc.robot.Constants.ElevatorConstants;
import edu.wpi.first.cameraserver.CameraServer;
import edu.wpi.first.cscore.UsbCamera;
import edu.wpi.first.util.datalog.IntegerArrayLogEntry;
import edu.wpi.first.wpilibj.AddressableLED;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.DriverStation.Alliance;
import edu.wpi.first.wpilibj.GenericHID;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.button.CommandJoystick;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.commands.*;
import frc.robot.subsystems.*;

import com.pathplanner.lib.auto.AutoBuilder;
import com.pathplanner.lib.auto.NamedCommands;
import com.pathplanner.lib.commands.PathPlannerAuto;
import com.pathplanner.lib.events.EventTrigger;


/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and button mappings) should be declared here.
 */
public class RobotContainer {

    /* Controllers */
    //private final Joystick driver = new Joystick(0);
    private final CommandXboxController m_driverController = new CommandXboxController(
       OperatorConstants.kDriverControllerPort);

    private final CommandJoystick m_operatorController = new CommandJoystick(OperatorConstants.kOperatorControllerPort);
    //private final JoystickButton robotCentric = new JoystickButton(m_driverController, XboxController.Button.kLeftBumper.value);
    private final SendableChooser<Command> autoChooser;

    /* Subsystems */
    private final Swerve s_Swerve = new Swerve();
    //public final Elevator elevatorMotor1 = new Elevator(ElevatorConstants.CANIDMotor1);
    //public final Elevator elevatorMotor2 = new Elevator((ElevatorConstants.CANIDMotor2));
    //private final Claw claw = new Claw(elevatorMotor1);
    //private PositionState currentState = PositionState.Home;
    //private final Intake intake = new Intake();
    //private final UsbCamera frontCamera;

    public final LEDSubsystem led = new LEDSubsystem();
    
    
    /** The container for the robot. Contains subsystems, OI devices, and commands. */
    public RobotContainer() {
        //Establish named commands and event triggers for auto
        

        //Builds auto, must be done after named commands and event triggers are configured
        autoChooser = AutoBuilder.buildAutoChooser("Back L4 Right");
        /*Adds autos to autochooser to show on Smart Dashboard 
         * name is what you want it to show on dashboard. autoname is the pathplanner name */
        autoChooser.addOption("Test Named Command", AutoBuilder.buildAuto("Test Named Command"));
        //autoChooser.addOption("New New New", AutoBuilder.buildAuto("New New New Auto"));
        autoChooser.addOption("Forward Blue 1M", AutoBuilder.buildAuto("Forward Blue 1M")); 
        
        SmartDashboard.putData("Auto Chooser", autoChooser);
    
        SmartDashboard.putBoolean("autoWorking", false);

        //if (DriverStation.getAlliance().orElse(Alliance.Blue) == Alliance.Blue)
        //{ 
            s_Swerve.setDefaultCommand(
                new TeleopSwerve(
                    s_Swerve, 
                    () -> -m_driverController.getLeftY(),
                    () -> -m_driverController.getLeftX(), 
                    () -> -m_driverController.getRightX(), 
                    () -> true
                )
            );
        //}
        //else if (DriverStation.getAlliance().orElse(Alliance.Blue) == Alliance.Red)
        //{
            /*s_Swerve.setDefaultCommand(
                new TeleopSwerve(
                    s_Swerve, 
                    () -> m_driverController.getLeftY(),
                    () -> m_driverController.getLeftX(), 
                    () -> m_driverController.getRightX(), 
                    () -> true
                )
            );*/
        //}
        
        // Configure the button bindings
        configureButtonBindings();

    }

    /**
     * Use this method to define your button->command mappings. Buttons can be created by
     * instantiating a {@link GenericHID} or one of its subclasses ({@link
     * edu.wpi.first.wpilibj.Joystick} or {@link XboxController}), and then passing it to a {@link
     * edu.wpi.first.wpilibj2.command.button.JoystickButton}.
     */
    private void configureButtonBindings() {
        /* Driver Buttons */
        //m_driverController.button(ButtonMap.Callibration).onTrue(new InstantCommand(() -> s_Swerve.zeroHeading()));

    }

    

    /**
     * Use this to pass the autonomous command to the main {@link Robot} class.
     *
     * @return the command to run in autonomous
     */
    public Command getAutonomousCommand() {
        /* Run the path selected from the auto chooser */
        return autoChooser.getSelected();
        
    }
}