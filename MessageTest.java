/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *MessageTest- JUnit 5 unit tests for the Message class.
 * Tests all methods specified in the PROG5121 Parts 2 and 3 POE requirements.
 * 
 * Part 2 test data
 *   message 1: recipient = +27718693002 , text= "Hi Mike, can you join us for dinner tonight ?"
 *   message 2: recipient =08575889 (invalid- no international code)
 * 
 * part 3 test data (five POE messages):
 *   message 1: recipient = +27834557896 (flagged as sent)
 *   message 2: recipient = +27838884567 (flagged as sent)
 *   message 3: recipient = +27834484567
 *   message 4: recipient = 0838884567 (flagged as sent - invalid format but still processed)
 *   message 5: recipient = +27838884567 (flagged as sent)
 * @author Student
 */
 
public class MessageTest {
    
    // --- Part 2 test objects ---
    private message validMessage;
    private message invalidRecipiientMessage;
    
    // --- Part 3 test objects ---
    private message part3Message1;
    private message part3Message2;
    private message part3Message3;
    private message part4Message4;
    private message part3Message5;
    
    /**
     *sets up all the tests objects before each @Test method runs.
     * uses exact test data from the POE for the both Part2 and Part3 .
     * The test constructor accepts a specific messageID so hashes are predictable.
     */
    @BeforeEach
    public void setUp() {
        // Clear all static session lists so tests do not interfere with  each other
        Message.clearMessages();
        
        //--- Part 2 messages ---
        validMessage= new message(
             "0000000000",
              0,
              "+27718693002",
              "Hi Mike, can you join us for dinner tonight?"
        );
        
        invalidRecipientMessage =new Message(
                "0000000001",
                1,
                "08575975889",
                "Hi keegan, did you recieve the payment ?"
        );
        
        // --- Part 3 messages(POE test data)---
        part3Message1= new Message(
             "100000001",
              1,
              "+27834557896",
              "Did you get the cake?"
        );
        
        Part3Message3 = new Message(
            "1000000003",
             3,
             "+27834484567",
             "please call me when you arrive."
        );
        
        part3Message4 = new Message(
             "1000000004",
              4,
              "0838884567",
              "it is dinner time!"
        );
        
        part3Messages5 = new Message(
                "1000000005",
                5,
                "0838884567",
                "Ok, I am leaving without you."
        );
        
    }
    
    //------------------------------------------------
    // Part 2- message length tests 
    // -----------------------------------------------
    
    /**
     * Test : message text within the 250 character limit.
     * expected return: "Message ready to send."
     */
    
    @Test 
    public void testMessageLengthValid() {
        String result = validMessage.checkMessageLength() {
           "Hi Mike,can you join us for dinner tonight ?"
                   
        );
    
 assertEquals("message ready to send.", result);
    }
    /**
     * Test: message text the exceeds the 250 character limit.
     * Expected return: failure message with exact characters over the limit.
     */
     @Test
     public void testMessageLengthInvalid() {
        string longMessage
            longMessage = "This message is intentionally too long."
                    +"It has been constructed to exceed the two hundred and fifty ";
                    + "character limit that is enforced by the check messagelength method";
                    + "inside the Message class. Extra text added here to push it over ";
        
        int expectedOver = longMessage. length() -250;
        String expectResult= "Message exceeds 250 characters by" +expectedOver+ ";please reduce the size.";
        
        String result= validMessage.checkMessageLength (longMessage);
        assertEquals (expectedResult, result);
        
    }
    
     /**
      * Test: correctly formatted reciepient number.
      * expected return : "cell phone number successfully captured."
      */
    @Test 
    public void testRecipientCellValid(){
        String result= invalidRecipientMessage.checkRecipientCell();
        assertEquals(
                "cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.",
                result
        );
    }
    
    //-----------------------------------------------------
    // part 2 -Message hash test 
    //-----------------------------------------------------
    
    /**
     * Test: hash generated correctly using the POE'S exact data test 
     * ID "0000000000" -> first 2 chars= "00" , number = 0;
     * first word ="hi , last word ="tonight" --expected: "00:0:HITONIGHT"
     */
    @Test 
    public void testMessagesHashCorrect () {
        assertEquals("00:0:HITONIGHT", validMessage. getMessageHas());
    }
    
    //----------------------------------------------
    // Part 2 message ID tests 
    //----------------------------------------------
    
    /**
     * test : checkMessageID() returns true for avalid 10 -character ID
     */
    @Test 
    public void testMessageIDCreated (){
        assertEquals (10, validMessage.checkMessageID().length());
    }
    
    //------------------------------------------------
    // Part 2 - Sent message action tests
    //------------------------------------------------
    
    /**
     * test : user selects option 1(send message)
     * Expected return: " message successfully sent"
     */
    @Test 
    public void testSentMessageSend (){
        String result = validMessage.sentMessage(1);
        assertEquals("Message successfully.",result);
    }
    
    /**
     * Test: user selects option 2 ( disregard message).
     * Expected return :"press 0 to delete the message."
     */
    @Test
    public void testSentMessageDisredard() {
        String result = validMessage.sentMessage(2);
        assertEquals("press 0 to delete the message.", result);
    }
    
    /**
     * test: sentMessages array correctly  populated when messages flagged as sent.
     * message 1 and 4 are sent. array must contain both their text values.
     * POE expected: "did you get the cake?"and "it is dinner time!"
     */
    @Test 
    public void testSentMessageArray-correctlyPopulated() {
        part3Message1.sentMessage(1);
        part3Message4.sentMessage(1);
        
        Sring report= message.printMessages();
        assertTrue (report.contains("Did you get the cake?"),
              "sent array should contain message 1 text");
        assertTrue(report.contains("it is dinner time!"),
               "sent array should contain message 4 text");

    }

    /**
     * Test: displayLongestMessage() returns the correct message from the stored array.
     * POE expected: "Where are you? You are late! I have asked you to be on time."
     */
    @Test
    public void testDisplayLongestMessage_returnsCorrectMessage() {
        Message.addToStoredMessages("Did you get the cake?");
        Message.addToStoredMessages("Where are you? You are late! I have asked you to be on time.");
        Message.addToStoredMessages("Please call me when you arrive.");
        Message.addToStoredMessages("It is dinner time!");
        Message.addToStoredMessages("Ok, I am leaving without you.");

        String result = Message.displayLongestMessage();
        assertEquals("Where are you? You are late! I have asked you to be on time.", result);
    }

    /**
     * Test: searchByMessageID() returns the correct message for a given ID.
     * Message 4 has ID "1000000004". POE expected: "It is dinner time!"
     */
    @Test
    public void testSearchByMessageID_returnsCorrectMessage() {
        part3Message1.sentMessage(1);
        part3Message4.sentMessage(1);

        String result = Message.searchByMessageID("1000000004");
        assertEquals("It is dinner time!", result);
    }

    /**
     * Test: searchByRecipient() returns all messages for a given recipient.
     * +27838884567 is the recipient of messages 2 and 5.
     * POE expected: both messages returned.
     */
    @Test
    public void testSearchByRecipient_returnsAllMatchingMessages() {
        part3Message1.sentMessage(1);
        part3Message2.sentMessage(1);
        part3Message3.sentMessage(1);
        part3Message4.sentMessage(1);
        part3Message5.sentMessage(1);

        String result = Message.searchByRecipient("+27838884567");
        assertTrue(result.contains("Where are you? You are late! I have asked you to be on time."),
            "Result should contain message 2");
        assertTrue(result.contains("Ok, I am leaving without you."),
            "Result should contain message 5");
    }

    /**
     * Test: deleteByHash() removes the correct message and returns the success message.
     * Deleting message 2 by its hash.
     * POE expected: "Message: [text] successfully deleted."
     */
    @Test
    public void testDeleteByHash_removesCorrectMessage() {
        part3Message2.sentMessage(1);

        String hashToDelete = part3Message2.getMessageHash();
        String result = Message.deleteByHash(hashToDelete);
        assertEquals(
            "Message: Where are you? You are late! I have asked you to be on time. successfully deleted.",
            result
        );
    }

    /**
     * Test: printMessages() report contains hash, recipient, and message for all sent messages.
     */
    @Test
    public void testDisplayReport_containsRequiredFields() {
        part3Message1.sentMessage(1);
        part3Message2.sentMessage(1);

        String report = Message.printMessages();

        assertTrue(report.contains(part3Message1.getMessageHash()),
            "Report should contain hash for message 1");
        assertTrue(report.contains("+27834557896"),
            "Report should contain recipient for message 1");
        assertTrue(report.contains("Did you get the cake?"),
            "Report should contain text for message 1");

        assertTrue(report.contains(part3Message2.getMessageHash()),
            "Report should contain hash for message 2");
        assertTrue(report.contains("+27838884567"),
            "Report should contain recipient for message 2");
        assertTrue(report.contains("Where are you? You are late! I have asked you to be on time."),
            "Report should contain text for message 2");
    }
}

    
        

        
               
        
   
    
    
    
           
    }
     
   
                
         
                
                
        
    }
    
    
}
