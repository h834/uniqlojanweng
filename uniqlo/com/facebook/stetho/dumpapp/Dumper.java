package com.facebook.stetho.dumpapp;

import a0.f;
import java.io.InputStream;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.apache.commons.cli.ParseException;
import ot.a;
import ot.b;
import ot.c;
import ot.d;

/* loaded from: classes.dex */
public class Dumper {
    private final Map<String, DumperPlugin> mDumperPlugins;
    private final GlobalOptions mGlobalOptions;
    private final b mParser;

    public Dumper(Iterable<DumperPlugin> iterable) {
        this(iterable, new c());
    }

    private int doDump(InputStream inputStream, PrintStream printStream, PrintStream printStream2, String[] strArr) {
        a a10 = this.mParser.a(this.mGlobalOptions.options, strArr);
        if (a10.a(this.mGlobalOptions.optionHelp.f26926a)) {
            dumpUsage(printStream);
            return 0;
        }
        if (a10.a(this.mGlobalOptions.optionListPlugins.f26926a)) {
            dumpAvailablePlugins(printStream);
            return 0;
        }
        if (!a10.f26917a.isEmpty()) {
            dumpPluginOutput(inputStream, printStream, printStream2, a10);
            return 0;
        }
        dumpUsage(printStream2);
        return 1;
    }

    private void dumpAvailablePlugins(PrintStream printStream) {
        ArrayList arrayList = new ArrayList();
        Iterator<DumperPlugin> it = this.mDumperPlugins.values().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getName());
        }
        Collections.sort(arrayList);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            printStream.println((String) it2.next());
        }
    }

    private void dumpPluginOutput(InputStream inputStream, PrintStream printStream, PrintStream printStream2, a aVar) {
        ArrayList arrayList = new ArrayList(aVar.f26917a);
        if (arrayList.size() >= 1) {
            String str = (String) arrayList.remove(0);
            DumperPlugin dumperPlugin = this.mDumperPlugins.get(str);
            if (dumperPlugin != null) {
                dumperPlugin.dump(new DumperContext(inputStream, printStream, printStream2, this.mParser, arrayList));
                return;
            }
            throw new DumpException(f.i("No plugin named '", str, "'"));
        }
        throw new DumpException("Expected plugin argument");
    }

    private void dumpUsage(PrintStream printStream) {
        d dVar = new d();
        printStream.println("Usage: dumpapp [options] <plugin> [plugin-options]");
        PrintWriter printWriter = new PrintWriter(printStream);
        try {
            dVar.c(printWriter, this.mGlobalOptions.options);
        } finally {
            printWriter.flush();
        }
    }

    private static Map<String, DumperPlugin> generatePluginMap(Iterable<DumperPlugin> iterable) {
        HashMap hashMap = new HashMap();
        for (DumperPlugin dumperPlugin : iterable) {
            hashMap.put(dumperPlugin.getName(), dumperPlugin);
        }
        return Collections.unmodifiableMap(hashMap);
    }

    public int dump(InputStream inputStream, PrintStream printStream, PrintStream printStream2, String[] strArr) {
        try {
            return doDump(inputStream, printStream, printStream2, strArr);
        } catch (DumpException e10) {
            printStream2.println(e10.getMessage());
            return 1;
        } catch (DumpappOutputBrokenException e11) {
            throw e11;
        } catch (RuntimeException e12) {
            e12.printStackTrace(printStream2);
            return 1;
        } catch (ParseException e13) {
            printStream2.println(e13.getMessage());
            dumpUsage(printStream2);
            return 1;
        }
    }

    public Dumper(Iterable<DumperPlugin> iterable, b bVar) {
        this.mDumperPlugins = generatePluginMap(iterable);
        this.mParser = bVar;
        this.mGlobalOptions = new GlobalOptions();
    }
}
