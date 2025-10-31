package bh;

import android.util.Log;
import com.facebook.stetho.common.Utf8Charset;
import h2.p0;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.Iterator;
import java.util.TreeSet;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.regex.Pattern;
import org.json.JSONException;

/* compiled from: ConfigGetParameterHandler.java */
/* loaded from: classes2.dex */
public final class e {

    /* renamed from: e, reason: collision with root package name */
    public static final Pattern f6794e;

    /* renamed from: f, reason: collision with root package name */
    public static final Pattern f6795f;

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f6796a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    public final Executor f6797b;

    /* renamed from: c, reason: collision with root package name */
    public final b f6798c;

    /* renamed from: d, reason: collision with root package name */
    public final b f6799d;

    static {
        Charset.forName(Utf8Charset.NAME);
        f6794e = Pattern.compile("^(1|true|t|yes|y|on)$", 2);
        f6795f = Pattern.compile("^(0|false|f|no|n|off|)$", 2);
    }

    public e(ScheduledExecutorService scheduledExecutorService, b bVar, b bVar2) {
        this.f6797b = scheduledExecutorService;
        this.f6798c = bVar;
        this.f6799d = bVar2;
    }

    public static HashSet b(b bVar) {
        HashSet hashSet = new HashSet();
        c c10 = bVar.c();
        if (c10 == null) {
            return hashSet;
        }
        Iterator<String> keys = c10.f6783b.keys();
        while (keys.hasNext()) {
            hashSet.add(keys.next());
        }
        return hashSet;
    }

    public static TreeSet c(c cVar, String str) {
        TreeSet treeSet = new TreeSet();
        Iterator<String> keys = cVar.f6783b.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (next.startsWith(str)) {
                treeSet.add(next);
            }
        }
        return treeSet;
    }

    public static String d(b bVar, String str) {
        c c10 = bVar.c();
        if (c10 == null) {
            return null;
        }
        try {
            return c10.f6783b.getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    public static void e(String str, String str2) {
        Log.w("FirebaseRemoteConfig", String.format("No value of type '%s' exists for parameter key '%s'.", str2, str));
    }

    public final void a(c cVar, String str) {
        if (cVar == null) {
            return;
        }
        synchronized (this.f6796a) {
            Iterator it = this.f6796a.iterator();
            while (it.hasNext()) {
                this.f6797b.execute(new p0(7, (mb.b) it.next(), str, cVar));
            }
        }
    }
}
