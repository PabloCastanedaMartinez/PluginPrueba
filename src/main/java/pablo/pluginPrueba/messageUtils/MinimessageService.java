package pablo.pluginPrueba.messageUtils;

import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Server;

public class MinimessageService implements IMessageService {
    Server server;
    MiniMessage mm = MiniMessage.miniMessage();

    public MinimessageService(Server server){
        this.server = server;
    }

    @Override
    public void sendMessage(Audience target, String message){
        target.sendMessage(mm.deserialize(message));
    }

    @Override
    public void sendConsoleMessage(String message){
        sendMessage(server.getConsoleSender(), message);
    }
}
