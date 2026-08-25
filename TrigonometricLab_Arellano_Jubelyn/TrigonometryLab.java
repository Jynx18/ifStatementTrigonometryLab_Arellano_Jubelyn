package com.mycompany.trigonometrylab;

import java.util.Scanner;
import java.lang.Math;

public class TrigonometryLab {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the problem number:");
         System.out.println("1. TRIGONOMETRIC FUNCTION CALCULATOR");
        System.out.println("2. ANGLE QUADRANT DETECTOR");
        System.out.println("3. RIGHT TRIANGLE SOLVER");
        System.out.println("4. TRIGONOMETRIC IDENTITY VERIFIER");
        System.out.println("5. WAVE PROPERTIES ANALYZER");
        
        ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        ///////////////////////////////////////////////////////PROBLEM 1//////////////////////////////////////////////////////////////
        int Problem = input.nextInt();
        if (Problem == 1) {
            System.out.println("TRIGONOMETRIC FUNCTION CALCULATOR");
           
            //Ask the user to input angle in degrees
            System.out.println("Enter an angle in degrees:");
            double angle1 = input.nextDouble();
            
            // Display the available trigonometric functions
            System.out.println("Choose a function:");
            System.out.println("1. Sine. ");
            System.out.println("2. Cosine. ");
            System.out.println("3. Tangent. ");
            System.out.println("4. All three.");
            
            // Ask the user to choose a trigonometric function
            System.out.println("Enter your choice.");
            int choice1 = input.nextInt();
            
            // Convert degrees to radians because Java's trigonometric functions
            // use radians instead of degrees.
            // Formula: radians = degrees × (π / 180)
            double radians = Math.toRadians(angle1);
            
            // SOLUTION 1: SINE
            if (choice1 == 1) {
                
                // Mathematical logic: sine represents the ratio of the opposite side to the hypotenuse
                //in a right triangle: sin(θ) = opposite / hypotenuse
                // For any angle, Math.sin() calculates the sine value
                  // using the angle in radians.
                System.out.println("Sine: " + Math.sin(radians));
                
                // SOLUTION 2: COSINE
            } else if (choice1 == 2) {
                
                // Mathematical logic: Cosine represents the ratio of the adjacent side
                //to the hypotenuse in a right triangle: cos(θ) = adjacent / hypotenuse
                //Math.cos() calculates the cosine value using the angle in radians.
                System.out.println("Cosine: " + Math.cos(radians));
                
                // SOLUTION 3: TANGENT
            } else if (choice1 == 3) {
                
                // Mathematical logic: Tangent represents the ratio of the opposite side
                // to the adjacent side: tan(θ) = opposite / adjacent
                // Tangent is undefined when cos(θ) = 0. This happens at 90° and 270°.
                if (angle1 == 90 || angle1 == 270) {
                    System.out.println("Tangent is undefine.");
                } else {
                    
                    //Mathematical logic: ngles close to 90° or 270° produce very large positive or negative tangent values.
                    // We check from 89° to 91° and from 269° to 271° to warn the user that the angle is close towhere tangent becomes undefined.
                    if ((angle1 >= 89 && angle1 <= 91)
                            || (angle1 >= 269 && angle1 <= 271)) {
                        System.out.println("WARNING: Angle is close to undefine.");
                        
                        // Calculate tangent using: tan(θ) = sin(θ) / cos(θ)
                        System.out.println("Tangent: " + Math.tan(radians));
                    } else {
                        
                        // For other angles, calculate tangent normally.
                         // Formula: tan(θ) = opposite / adjacent or tan(θ) = sin(θ) / cos(θ)
                        System.out.println("Tangent: " + Math.tan(radians));
                    }
                }
                
                // SOLUTION 4: ALL THREE FUNCTIONS
            } else if (choice1 == 4) {
                
                // Mathematical logic for sine: sin(θ) = opposite / hypotenuse
                System.out.println("Sine: " + Math.sin(radians));
                
                //Mathematical logic for cosine: cos(θ) = adjacent / hypotenuse
                System.out.println("Cosine: " + Math.cos(radians));
                
                //Mathematical logic for tangent: tan(θ) = sin(θ) / cos(θ)
                // Tangent becomes undefined when cos(θ) = 0. This occurs at 90° and 270°.
                
                // Check exact undefined angles FIRST.
                  // Mathematical logic: Tangent represents the ratio of the opposite side
                // to the adjacent side: tan(θ) = opposite / adjacent
                // Tangent is undefined when cos(θ) = 0. This happens at 90° and 270°.
                if (angle1 == 90 || angle1 == 270) {
                    System.out.println("Tangent is undefine.");
                } else {
                    
                    //Mathematical logic: ngles close to 90° or 270° produce very large positive or negative tangent values.
                    // We check from 89° to 91° and from 269° to 271° to warn the user that the angle is close towhere tangent becomes undefined.
                    if ((angle1 >= 89 && angle1 <= 91)
                            || (angle1 >= 269 && angle1 <= 271)) {
                        System.out.println("WARNING: Angle is close to undefine.");
                        
                        // Calculate tangent using: tan(θ) = sin(θ) / cos(θ)
                        System.out.println("Tangent: " + Math.tan(radians));
                    } else {
                        
                        // For other angles, calculate tangent normally.
                         // Formula: tan(θ) = opposite / adjacent or tan(θ) = sin(θ) / cos(θ)
                        System.out.println("Tangent: " + Math.tan(radians));
                    }
                }
            }
                                    //Critical Thinking Questions:

                //1. Why do we need to convert angles from degrees to radians?
                //Answer:We convert degrees to radians because Java's trigonometric functions use radians 
                //as their input. Converting the angle ensures that the calculated sine, cosine, and 
                //tangent values are mathematically correct.
                
                //2. What makes tangent undefined at certain angles?
                //Answer: Tangent becomes undefined when cosine equals zero because tangent is calculated as 
                //sine divided by cosine. Division by zero is undefined. This occurs at 90° and 270° within one complete rotation.
                //At 90 degrees, sine is 1 and cosine is 0, so the calculation becomes 1 divided by 0, which is undefined.
                
                //3. How could you modify this program to also calculate reciprocal functions (cosecant, secant, cotangent)?
                //I could add options for cosecant, secant, and cotangent. The program would calculate them using the reciprocals of sine, 
                //cosine, and tangent. I would also add conditions to check when the denominator equals zero 
                //because reciprocal functions become undefined in those cases.
                
                
                  ///////////////////////////////////////////////////////////////////////////////////////////////////////////
            ////////////////////////////////////////////////////PROBLEM 2//////////////////////////////////////////////////
            
        } else if (Problem == 2) {
            System.out.println("ANGLE QUADRANT DETECTOR");
           
            // Ask the user to enter an angle in degrees
            System.out.println("Enter an angle in degrees °:");
            double angle2 = input.nextDouble();
           
            // Normalize the angle to keep it between 0° and 360°
            // The % 360 removes complete rotations.
            // Example: 450° becomes 90° because 450 % 360 = 90
            angle2 = angle2 % 360;
            
            // If the angle is negative, add 360°
            // This converts negative angles into their equivalent positive angle.
            // Example: -90° becomes 270°
            if (angle2 < 0) {
                angle2 = angle2 + 360;
            } 
             // Display the normalized angle
                System.out.println("Normalized angle: " + angle2);
                
                // 0° and 360° point in the same direction.
                // Both angles lie on the Positive X-Axis.
                // At this axis:
                // sin = 0, cos = +1, and tan = 0
            if (angle2 == 0 || angle2 == 360) {
                System.out.println("Location: Positive X-Axis");
                System.out.println("Sine: 0, Cosine: Positive (+1), Tangent: 0");
                
              // 90° lies on the Positive Y-Axis.
              // At this axis:
             // sin = +1, cos = 0
             // tan = sin/cos, so tan is undefined because division by 0 is undefined.
            } else if (angle2 == 90) {
                System.out.println("Location: Positive Y-Axis");
                System.out.println("Sine: Positive (+1), Cosine: 0, Tangent: Undefined");
                
             // 180° lies on the Negative X-Axis.
            // At this axis:
            // sin = 0, cos = -1, and tan = 0
            } else if (angle2 == 180) {
                System.out.println("Location: Negative X-Axis");
                System.out.println("Sine: 0, Cosine: Negative (-1), Tangent: 0");
                
           // 270° lies on the Negative Y-Axis.
          // At this axis:
          // sin = -1, cos = 0
         // tan is undefined because tan = sin/cos and cos = 0.
            } else if (angle2 == 270) {
                System.out.println("Location: Negative Y-Axis");
                System.out.println("Sine: Negative (-1), Cosine: 0, Tangent: Undefined");
            
             // Angles from 0° to 90° are in Quadrant I.
        // In Quadrant I, both x and y values are positive.
        // Therefore:
        // sine = positive, cosine = positive, tangent = positive
        
            } else if (angle2 > 0 && angle2 < 90) {
                    System.out.println("Quadrant:  I");
                    System.out.println("Sine: Positive (+) ");
                    System.out.println("Cosine: Positive (+) ");
                    System.out.println("Tangent: Positive (+) ");
                    
         // Angles from 90° to 180° are in Quadrant II.
        // In Quadrant II:
        // y is positive, so sine is positive.
        // x is negative, so cosine is negative.
        // tan = sin/cos, so positive ÷ negative = negative.
                } else if (angle2 > 90 && angle2 < 180) {
                    System.out.println("Quadrant:  II");
                    System.out.println("Sine: Positive (+) ");
                    System.out.println("Cosine: Negative (-) ");
                    System.out.println("Tangent: Negative (-) ");
                    
         // Angles from 180° to 270° are in Quadrant III.
        // In Quadrant III:
        // both x and y are negative.
        // Therefore:
        // sine = negative, cosine = negative.
        // tan = sin/cos, so negative ÷ negative = positive.
                } else if (angle2 > 180 && angle2 < 270) {
                    System.out.println("Quadrant:  III");
                    System.out.println("Sine: Negative (-) ");
                    System.out.println("Cosine: Negative (-) ");
                    System.out.println("Tangent: Positive (+) ");
                    
         // Angles from 270° to 360° are in Quadrant IV.
        // In Quadrant IV:
        // y is negative, so sine is negative.
        // x is positive, so cosine is positive.
        // tan = sin/cos, so negative ÷ positive = negative.
                } else if (angle2 > 270 && angle2 < 360) {
                    System.out.println("Quadrant:  IV");
                    System.out.println("Sine: Negative (-) ");
                    System.out.println("Cosine: Positive (+) ");
                    System.out.println("Tangent: Negative (-) ");
                }
            
            
            
 //                       Critical Thinking Questions:
//
//               1. Why is it important to normalize angles before determining their quadrant?
//                   Normalizing angles is important because an angle can be greater than 360°
//                   or less than 0°. Normalization converts the angle into an equivalent
//                   angle between 0° and 360°, making it easier to identify the correct quadrant.
//                   Example: 450° becomes 90° because 450° and 90° point in the same direction.
//
//              2. How does the sign of trigonometric functions change across different quadrants?
//                  The signs of sine, cosine, and tangent depend on the quadrant.
//
//                  Quadrant I:   Sine (+), Cosine (+), Tangent (+)
//                  Quadrant II:  Sine (+), Cosine (-), Tangent (-)
//                  Quadrant III: Sine (-), Cosine (-), Tangent (+)
//                  Quadrant IV:  Sine (-), Cosine (+), Tangent (-)
//
//                  3. What special considerations are needed for angles exactly on the axes?
//                      Angles exactly on the axes include 0°, 90°, 180°, 270°, and 360°.
//                      These angles do not belong to any quadrant because they lie directly
//                      on the x-axis or y-axis.
//                      At 90° and 270°, tangent is undefined because:
//                      tan(θ) = sin(θ) / cos(θ)
//                       and cosine equals 0 at these angles.
//                       Therefore, axis angles need to be checked separately when determining
//                       the quadrant and calculating trigonometric functions.

                    ///////////////////////////////////////////////////////////////////////////////////////////////////////////
            ////////////////////////////////////////////////////PROBLEM 3///////////////////////////////////////////////////////
        } else if (Problem == 3) {

            //show the available choices to the user
            System.out.println("RIGHT TRIANGLE SOLVER");
            System.out.println("1. Two sides");
            System.out.println("2. One side and One angle");
            System.out.println("Enter your choice:  ");
            int choice2 = input.nextInt();

            //Variable for three sides
            double opposite;
            double adjacent ;
            double hypotenuse;

            // Variable for 3 angles
            // Angle C is always 90 because this is the right angle
            double angleA ;
            double angleB ;
            double angleC = 90;

            // Variable for the area of the triangle
            double area;

            // if the user knows the 2 sides
            if (choice2 == 1) {
                System.out.println("Choose the two known sides: ");
                System.out.println("1. Opposite and Hypotenuse");
                System.out.println("2. Adjacent and Hypotenuse");
                System.out.println("3. Opposite and Adjacent");
                System.out.println("Enter your choice");
                int sideChoice = input.nextInt();
                // Opposite and Hypotenuse are known
                if (sideChoice == 1) {

                    // Get the opposite side
                    System.out.println("Enter opposite side: ");
                    opposite = input.nextDouble();

                    // Get the hypotenuse side
                    System.out.println("Enter Hypotenuse: ");
                    hypotenuse = input.nextDouble();

                    // check if the values form a valid triangle
                    if (opposite > 0 && hypotenuse > opposite) {

                        System.out.println("RESULT:  ");

                        //calculate the adjacent side
                        adjacent = Math.sqrt(hypotenuse * hypotenuse - opposite * opposite);
                        System.out.println("Adjacent:  " + adjacent);
                        System.out.println("Opposite:  " + opposite);
                        System.out.println("Hypotenuse:  " + hypotenuse);

                        // Find Angle A using sine
                        angleA = Math.toDegrees(Math.asin(opposite / hypotenuse));
                        System.out.println("Angle A:  " + angleA + "°");

                        // Find the angle b
                        angleB = 90 - angleA;
                        System.out.println("Angle B:  " + angleB + "°");

                        //Area=1/2 x adjacent x opposite
                        area = (adjacent * opposite) / 2;
                        System.out.println("Area:  " + area);

                    } else {
                        System.out.println("INVALID INPUT. ");
                        System.out.println("Hypotenuse must be greater than opposite.");
                    }
                    //if the Adjacent and Hypotenuse are knows
                } else if (sideChoice == 2) {

                    // Get the adjacent side
                    System.out.println("Enter Adjacent side: ");
                    adjacent = input.nextDouble();

                    // Get the hypotenuse side
                    System.out.println("Enter Hypotenuse: ");
                    hypotenuse = input.nextDouble();

                    // check if the values form a valid triangle
                    if (adjacent > 0 && hypotenuse > adjacent) {

                        System.out.println("RESULTS:  ");

                        //calculate the opposite side
                        opposite = Math.sqrt(hypotenuse * hypotenuse - adjacent * adjacent);
                        System.out.println("Opposite:  " + opposite);
                        System.out.println("Adjacent:  " + adjacent);
                        System.out.println("Hypotenuse:  " + hypotenuse);

                        // Find Angle A using cos
                        angleA = Math.toDegrees(Math.acos(adjacent / hypotenuse));
                        System.out.println("Angle A:  " + angleA + "°");

                        // Find angle B 
                        angleB = 90 - angleA;
                        System.out.println("Angle B:  " + angleB + "°");

                        //Area=1/2*adjacent*opposite
                        area = (adjacent * opposite) / 2;
                        System.out.println("Area:  " + area);

                    } else {
                        System.out.println("INVALID INPUT");
                        System.out.println("Hyotenuse must be greater than adjacent.");
                    }
                } else if (sideChoice == 3) {

                    //Get the opposite side
                    System.out.println("Enter Opposide side:  ");
                    opposite = input.nextDouble();

                    //Get the adjacent side
                    System.out.println("Enter Adjacent side:  ");
                    adjacent = input.nextDouble();

                    //Check if the values are positive
                    if (opposite > 0 && adjacent > 0 ) {

                        System.out.println("RESULTS:  ");

                        //calculate the hypotenuse side
                        hypotenuse = Math.sqrt(opposite * opposite + adjacent * adjacent);
                        System.out.println("Hypotenuse:  " + hypotenuse);
                        System.out.println("Opposite:  " + opposite);
                        System.out.println("Adjacent:  " + adjacent);

                        //Fing angle a using tan
                        angleA = Math.toDegrees(Math.atan(opposite / adjacent));
                        System.out.println("Angle A:  " + angleA);

                        //calculate angle B
                        angleB = 90 - angleA;
                        System.out.println("Angle B:  " + angleB);

                        //Area=1/2*adjacent*opposite
                        area = (adjacent * opposite) / 2;
                        System.out.println("Area:  " + area);

                    } else {
                        System.out.println("Sides must be positive.");
                    }
                }else {
                     System.out.println("INVALID CHOICE.");
                     System.out.println("Please choose 1, 2, or 3.");
                }
                // if user knows one side ang one angle
            } else if (choice2 == 2){
                System.out.println("Which side do you know?");
                System.out.println("1. Opposite");
                System.out.println("2. Adjacent");
                System.out.println("3. Hypotenuse");
                System.out.println("Choose:  ");
                int sideChoice2 = input.nextInt();
                
                System.out.println("Enter known Side:  ");
                double knownSide = input.nextDouble();
                
                System.out.println("Enter known Angle:  ° ");
                double knownAngle = input.nextDouble();
                
                //check if side and angle are valid
                if (knownSide > 0 && knownAngle > 0 && knownAngle < 90){
                    
                    //The given angle is angle A
                    angleA = knownAngle;
                    System.out.println("Angle A:  " + angleA +  "°");
                    
                    // the two non-right angle add up
                    angleB = 90 - angleA;
                    System.out.println("Angle B:  " + angleB + "°");
                    System.out.println("Angle C:  " + angleC + "°");
                    
                    //if known side is opposite
                    if(sideChoice2 == 1){
                    
                    opposite = knownSide;
                    System.out.println("Opposite:  " + opposite);
                    
                    //Find hypotenuse using sine 
                    hypotenuse = opposite / Math.sin(Math.toRadians(angleA));
                    System.out.println("Hypotenuse:  " + hypotenuse);
                    
                    //find adjacent using tangent
                    adjacent = opposite / Math.tan(Math.toRadians(angleA));
                    System.out.println("Adjacent:  " + adjacent);
                    
                    //find area using Area = 1/2 x adjacent x opposite
                    area = (adjacent * opposite) / 2;
                    System.out.println("Area:  " + area);
                    
                    //If known side is Adjacent
                    } else if (sideChoice2 == 2){
                        
                        adjacent = knownSide;
                        System.out.println("Adjacent:  " + adjacent);
                        
                        //Find opposite using tangent
                        opposite = adjacent * Math.tan(Math.toRadians(angleA));
                        System.out.println("Opposite:  " + opposite);
                        
                        //find hypotenuse using cosine
                        hypotenuse = adjacent / Math.cos(Math.toRadians(angleA));
                        System.out.println("Hypotenuse:  " + hypotenuse);
                        
                        //find area of the triangle using Area = 1/2 * adjacent * opposite
                        area = (adjacent * opposite) / 2;
                        System.out.println("Area:  " + area);
                   
                    //if known side is Hypotenuse
                    } else if (sideChoice2  == 3){
                        
                        hypotenuse = knownSide;
                        System.out.println("Hypotenuse:  " + hypotenuse);
                        
                        // find opposite using sine
                        opposite = hypotenuse * Math.sin(Math.toRadians(angleA));
                        System.out.println("Opposite:  " + opposite);
                        
                        //find Adjacent using cosine
                        adjacent = hypotenuse * Math.cos(Math.toRadians(angleA));
                        System.out.println("Adjacent:  " + adjacent);
                        
                        //find area of the triangle using Area = 1/2 * adjacent * opposite
                        area = (adjacent * opposite ) / 2;
                        System.out.println("Area:  " + area);
                        
                    }
                    else{ 
                 System.out.println("INVALID CHOICE.");
                 System.out.println("Please choose 1, 2, or 3.");
            }
                } else {
                    System.out.println("INVALID INPUT. Side must be positive" + "and andle must be between 0°  and 90°");
                            
                }
            } else {
            
                 System.out.println("INVALID CHOICE.");
                 System.out.println("Please choose 1 or 2.");
            
            }
            
            //                  Critical Thinking Questions:
//
//                   1. Why must we validate that angles in a right triangle are less than 90°?
//                      The two non-right angles of a right triangle must be less than 90°.
//                      One angle is already exactly 90°, so the remaining two angles must
//                      be acute angles. If an angle is 90° or greater, the triangle cannot
//                      be a valid right triangle.
//
//                  2. How does your program handle the different cases of known values?
//                      The program checks what information the user knows.
//                      If the user knows two sides, the program uses the Pythagorean theorem
//                      or trigonometric relationships to find the missing sides and angles.
//                      If the user knows one side and one angle, the program uses sine,
//                      cosine, or tangent to calculate the missing sides.
//                      After finding the needed values, the program calculates the remaining
//                      angle and the area of the triangle.
//
//                  3. What would happen if a user entered values that don't form a valid right triangle?
//                      The program should validate the entered values before performing
//                      calculations. If the values do not form a valid right triangle,
//                      the program should display an error message instead of producing
//                      incorrect results.
//                      For example, side lengths must be positive, and the hypotenuse
//                       must be longer than either of the two legs.
//                       Otherwise, the mathematical calculations would produce invalid
//                      triangle values.

            ///////////////////////////////////////////////////////////////////////////////////////////////////////////
   ////////////////////////////////////////////////////PROBLEM 4///////////////////////////////////////////////////////
        } else if (Problem == 4) {
            System.out.println("Trigonometric Identity Verifier");

            // Ask the user to enter an angle in degrees
            System.out.println("Enter an angle in degrees:  ");
            double degrees2 = input.nextDouble();

            //convert degrees to radians
            double radians2 = Math.toRadians(degrees2);

            // Small allowed difference for decimal calculations
            double tolerance = 0.000001;

            //IDENTITY 1: sin²◘ + cos²◘ = 1
            //left side identity
            double left1 = Math.pow(Math.sin(radians2), 2) + Math.pow(Math.cos(radians2), 2);

            //right side identity
            double right1 = 1;

            //We use Math.abs so the difference is always positive
            double difference1 = Math.abs(left1 - right1);

            // If the difference is within the tolerance,
            // the identity is considered true
            if (difference1 <= tolerance) {
                System.out.println("Identity 1: TRUE");
            } else {
                System.out.println("Identity 1: FALSE");

                //Display if an identity doesn't hold
                System.out.println("Difference:  " + difference1);
            }

            // IDENTITY 2: 1 + tan²θ = sec²θ
            // Calculate the left side: 1 + tan²θ
            double left2 = 1 + Math.pow(Math.tan(radians2), 2);

            // identity of secθ
            double sec = 1 / Math.cos(radians2);

            // Calculate the right side sec²θ
            double right2 = Math.pow(sec, 2);

            //get the abs difference between the both sides
            double difference2 = Math.abs(left2 - right2);

            // check if the difference is within the tolerance
            if (difference2 <= tolerance) {
                System.out.println("Identity 2: TRUE");
            } else {
                System.out.println("Identity 2: FALSE ");

                //Display if an identity doesn't hold
                System.out.println("Difference:  " + difference2);
            }

            // IDENTITY 3: sin(2θ) = 2sinθcosθ
            // Calculate the left side: sin(2θ)
            double left3 = Math.sin(2 * radians2);

            // Calculate the right side: 2sinθcosθ
            double right3 = 2 * Math.sin(radians2) * Math.cos(radians2);

            // Get the abs difference between both sides
            double difference3 = Math.abs(left3 - right3);

            // check if the difference is within the tolerance
            if (difference3 <= tolerance) {
                System.out.println("Identity 3:  TRUE");
            } else {
                System.out.println("Identity 3:  FALSE ");

                //Display if an identity doesn't hold
                System.out.println("Difference:  " + difference3);
            }
            
            //                  Critical Thinking Questions:
//
//                   1. Why do we need a tolerance when comparing floating-point values?
//                       Floating-point calculations can produce small rounding errors because
//                      computers cannot represent every decimal value exactly.
//                      For example, a mathematical result of 1 may be stored as 0.9999999999.
//                      A tolerance allows the program to treat very small differences as equal.
//                      This prevents correct identities from being marked as false because
//                      of tiny calculation errors.
//
//                   2. Which identity might be most susceptible to floating-point precision
//                      issues and why?
//                      The identity 1 + tan²(θ) = sec²(θ) is more susceptible to precision
//                      issues, especially when the angle is close to 90° or 270°.
//                      Tangent and secant become very large near these angles, so small
//                      floating-point errors can become more noticeable during calculations.
//                      The identity sin²(θ) + cos²(θ) = 1 can also have small rounding errors,
//                      but the values of sine and cosine normally stay between -1 and 1.
//
//                  3. How could you extend this program to verify more complex identities?
//                      The program could be extended by adding more trigonometric identities,
//                      such as:
//
//                              sin(2θ) = 2sin(θ)cos(θ)
//                              cos(2θ) = cos²(θ) - sin²(θ)
//                               1 + cot²(θ) = csc²(θ)
//
//                       The program could ask the user to choose an identity, calculate both
//                       sides of the equation, and compare them using a tolerance.
//                      More identities could also be added using additional else-if statements.

            ///////////////////////////////////////////////////////////////////////////////////////////////////////////
   ////////////////////////////////////////////////////PROBLEM 5///////////////////////////////////////////////////////
        } else if (Problem == 5) {
            System.out.println("Wave Properties Analyzer");

            //asking the user for the wave properties
            System.out.println("Enter amplitude:  ");
            double amplitude = input.nextDouble();

            System.out.println("Enter frequency (Hz):  ");
            double frequency = input.nextDouble();

            System.out.println("Enter phse shift(degrees):  ");
            double phaseDegrees = input.nextDouble();

            System.out.println("Enter time(seconds):  ");
            double time = input.nextDouble();

            //check if the amplitude is valid
            if (amplitude < 0) {
                System.out.println("Invalid Amplitude.");

                //frequency must be greater than 0
            } else if (frequency <= 0) {
                System.out.println("Invalid Frequency.");

                //Time should not be negative
            } else if (time < 0) {
                System.out.println("Invalid time.");
            } else {
                //convert the phase shift from degree to radians
                double phase = Math.toRadians(phaseDegrees);

                //calculate the instantaneous wave value using  y = A sin(2πft + φ)
                //y: Instantaneous value (the specific amplitude at time(t)  
                //A: Peak amplitude (the maximum value the wave reaches)
                //F; Frequency (number of complete cycles per second, measured in Hertz/Hz)
                //T: Elapsed time (measured in seconds)
                //φ: Phase angle (the starting position of the wave at t = 0)
                double waveValue = amplitude * Math.sin(2 * Math.PI * frequency * time + phase);
                System.out.println("Instantaneous Value:  " + waveValue);

                //// Small tolerance for floating-point calculations
                double tolerance = 0.000001;

                //check if the value of the wave is at its peak
                if (Math.abs(waveValue - amplitude) <= tolerance) {
                    System.out.println("Position: Peak");

                    //check if the value of the wave is at its trough
                } else if (Math.abs(waveValue + amplitude) <= tolerance) {
                    System.out.println("Position:  Trough");

                    //check if the wave is at  zero
                } else if (Math.abs(waveValue) <= tolerance) {
                    System.out.println("Position: Zero-crossing");
                } else {
                    System.out.println("Postion: Between peak and trough");
                }
                // Calculate the period of the wave using T=1/f
                // Period is the time needed for one complete cycle
                double period = 1 / frequency;

                // Calculate the angle of the wave at the given time
                double currentAngle = 2 * Math.PI * frequency * time + phase;

                // A peak happens when the sine value reaches 1. 
                // The peak angle is π/2 plus complete cycles of 2π.
                double peakAngle = Math.PI / 2 + Math.ceil((currentAngle - Math.PI / 2) / (2 * Math.PI)) * 2 * Math.PI;

                double nextPeakTime = (peakAngle - phase) / (2 * Math.PI * frequency);

                // If the calculated peak is not after the current time,
                // move to the next cycle.
                if (nextPeakTime <= time + tolerance) {
                    nextPeakTime = nextPeakTime + period;
                }
                System.out.println("Next Peak Time:  " + nextPeakTime + "seconds");
            }
            
            //                      Critical Thinking Questions:
//
//                  1. How did you determine if the wave is at a peak or trough?
//                      The program checks the phase of the wave using the sine function.
//                      A peak occurs when the sine value is close to 1, which gives the
//                      maximum wave value equal to the amplitude.
//                      A trough occurs when the sine value is close to -1, which gives the
//                      minimum wave value equal to the negative amplitude.
//                      A tolerance is used because floating-point calculations can produce
//                      values slightly different from exactly 1 or -1.
//
//                  2. What mathematical approach did you use to find the next peak?
//                      The program uses the periodic nature of a sine wave.
//                      One complete cycle has an angle of 360° or 2π radians.
//                      A sine wave reaches a peak at 90° within each cycle.
//                      The program finds the next angle corresponding to 90° and then
//                      converts the phase angle back into time using:
//
//                               time = angle / angular frequency
//
//                      Angular frequency is calculated using:
//
//                                          ω = 2πf
//
//                      where f represents the frequency in hertz.
//
//                  3. How would you modify this program to handle non-sinusoidal waves?
//                      The program could be modified by using different mathematical models
//                      for different wave types.
//                       For example, a square wave could use a sign function, while a
//                      triangular wave could use a piecewise equation.
//                      The program could ask the user to select the wave type first,
//                      then use the appropriate formula to calculate the wave value,
//                       peaks, troughs, and zero crossings.

        } else {
            System.out.println("INVALID");
        }
    }
}
