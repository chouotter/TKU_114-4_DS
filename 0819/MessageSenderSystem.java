interface MessageSender {
    void send(String receiver, String message);
}


class EmailSender implements MessageSender {

    @Override
    public void send(String receiver, String message) {
        System.out.println("[Email]");
        System.out.println("寄給：" + receiver);
        System.out.println("內容：" + message);
    }
}


class SmsSender implements MessageSender {

    @Override
    public void send(String receiver, String message) {
        System.out.println("[SMS]");
        System.out.println("傳送給：" + receiver);
        System.out.println("內容：" + message);
    }
}


class ConsoleSender implements MessageSender {

    @Override
    public void send(String receiver, String message) {
        System.out.println("[Console]");
        System.out.println("接收者：" + receiver);
        System.out.println("訊息：" + message);
    }
}


public class MessageSenderSystem {

    // 只依賴 MessageSender，不管實際是哪一種 Sender
    public static void notify(
            MessageSender sender,
            String receiver,
            String message) {

        if (sender == null) {
            System.out.println("錯誤：sender 不可為 null");
            return;
        }

        if (receiver == null || receiver.trim().isEmpty()) {
            System.out.println("錯誤：receiver 不可為空白");
            return;
        }

        if (message == null || message.trim().isEmpty()) {
            System.out.println("錯誤：message 不可為空白");
            return;
        }

        sender.send(receiver, message);
    }


    public static void main(String[] args) {

        MessageSender email = new EmailSender();
        MessageSender sms = new SmsSender();
        MessageSender console = new ConsoleSender();

        System.out.println("=== 訊息發送系統 ===");

        notify(email, "student@example.com", "作業已經繳交成功");
        System.out.println();

        notify(sms, "0912345678", "今天下午三點上課");
        System.out.println();

        notify(console, "Sean", "系統測試訊息");
        System.out.println();

        // 測試錯誤資料
        notify(email, "", "測試訊息");
        notify(sms, "0912345678", "");
    }
}