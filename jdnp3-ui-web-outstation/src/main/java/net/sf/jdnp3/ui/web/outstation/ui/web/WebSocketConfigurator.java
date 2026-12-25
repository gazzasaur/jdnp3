package net.sf.jdnp3.ui.web.outstation.ui.web;

import jakarta.servlet.ServletContext;
import jakarta.websocket.DeploymentException;
import jakarta.websocket.server.ServerContainer;
import net.sf.jdnp3.ui.web.outstation.message.ws.core.DeviceWebSocket;
import net.sf.jdnp3.ui.web.outstation.message.ws.core.GlobalDeviceWebSocket;
import net.sf.jdnp3.ui.web.outstation.message.ws.core.StationWebSocket;

import org.eclipse.jetty.ee11.websocket.jakarta.server.config.JakartaWebSocketServletContainerInitializer;

public class WebSocketConfigurator implements JakartaWebSocketServletContainerInitializer.Configurator {
    public void accept(ServletContext servletContext, ServerContainer serverContainer) {
        try {
            serverContainer.addEndpoint(DeviceWebSocket.class);
            serverContainer.addEndpoint(GlobalDeviceWebSocket.class);
            serverContainer.addEndpoint(StationWebSocket.class);
        } catch (DeploymentException e) {
            throw new RuntimeException("Failed to deploy WebSocket endpoint", e);
        }
    }
}
