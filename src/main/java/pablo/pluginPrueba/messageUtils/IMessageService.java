package pablo.pluginPrueba.messageUtils;

import net.kyori.adventure.audience.Audience;

public interface IMessageService {
    public void sendMessage(Audience target, String message);
    public void sendConsoleMessage(String message);
}
