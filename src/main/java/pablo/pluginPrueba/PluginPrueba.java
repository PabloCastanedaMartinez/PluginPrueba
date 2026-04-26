package pablo.pluginPrueba;

import org.bukkit.plugin.java.JavaPlugin;
import pablo.pluginPrueba.messageUtils.IMessageService;
import pablo.pluginPrueba.messageUtils.MinimessageService;

public final class PluginPrueba extends JavaPlugin {

    private IMessageService messageService;

    private final String encendido
            = "<#27D6F5>Plugin activado con éxito</#27D6F5>";

    @Override
    public void onEnable() {
        this.messageService = new MinimessageService(getServer());

        messageService.sendConsoleMessage(encendido);
    }

    @Override
    public void onDisable() {
        /*** Mensaje de desactivación con colores: Rojo, Amarillo o Naranja ***/
    }
}
