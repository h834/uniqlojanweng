package com.facebook.stetho.dumpapp;

import ot.e;
import ot.g;

/* loaded from: classes.dex */
public class GlobalOptions {
    public final e optionHelp;
    public final e optionListPlugins;
    public final e optionProcess;
    public final g options;

    public GlobalOptions() {
        e eVar = new e("h", "help", "Print this help", false);
        this.optionHelp = eVar;
        e eVar2 = new e("l", "list", "List available plugins", false);
        this.optionListPlugins = eVar2;
        e eVar3 = new e("p", "process", "Specify target process", true);
        this.optionProcess = eVar3;
        g gVar = new g();
        this.options = gVar;
        gVar.a(eVar);
        gVar.a(eVar2);
        gVar.a(eVar3);
    }
}
