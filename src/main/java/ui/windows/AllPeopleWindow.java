package ui.windows;

import backend.services.PeopleService;
import com.googlecode.lanterna.gui2.*;
import ui.UIController;

import java.util.List;

public class AllPeopleWindow extends BasicWindow {

    private final UIController ui;
    private final PeopleService service;

    public AllPeopleWindow(UIController ui, PeopleService service) {
        super("All People");
        this.ui = ui;
        this.service = service;
        setHints(List.of(Hint.CENTERED));
        setComponent(build());
    }

    private Component build() {
        Panel panel = new Panel();
        panel.setLayoutManager(
                new LinearLayout(Direction.VERTICAL)
        );
        String p = service.getPerson(1);
        if(p == null) p = "whooops";
        panel.addComponent(new Label(p));
        panel.addComponent(new Button("Back", () -> ui.closeWindow(this)));

        return panel;
    }
}
