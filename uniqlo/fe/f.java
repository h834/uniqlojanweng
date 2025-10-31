package fe;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.internal.b;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.r;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import re.m;
import se.n;
import w.g;

/* compiled from: FirebaseApp.java */
/* loaded from: classes2.dex */
public final class f {

    /* renamed from: k, reason: collision with root package name */
    public static final Object f13780k = new Object();

    /* renamed from: l, reason: collision with root package name */
    public static final w.b f13781l = new w.b();

    /* renamed from: a, reason: collision with root package name */
    public final Context f13782a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13783b;

    /* renamed from: c, reason: collision with root package name */
    public final h f13784c;

    /* renamed from: d, reason: collision with root package name */
    public final re.i f13785d;

    /* renamed from: g, reason: collision with root package name */
    public final m<kg.a> f13788g;
    public final fg.b<of.b> h;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f13786e = new AtomicBoolean(false);

    /* renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f13787f = new AtomicBoolean();

    /* renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f13789i = new CopyOnWriteArrayList();

    /* renamed from: j, reason: collision with root package name */
    public final CopyOnWriteArrayList f13790j = new CopyOnWriteArrayList();

    /* compiled from: FirebaseApp.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a(boolean z10);
    }

    /* compiled from: FirebaseApp.java */
    /* loaded from: classes2.dex */
    public static class b implements b.a {

        /* renamed from: a, reason: collision with root package name */
        public static final AtomicReference<b> f13791a = new AtomicReference<>();

        @Override // com.google.android.gms.common.api.internal.b.a
        public final void a(boolean z10) {
            synchronized (f.f13780k) {
                Iterator it = new ArrayList(f.f13781l.values()).iterator();
                while (it.hasNext()) {
                    f fVar = (f) it.next();
                    if (fVar.f13786e.get()) {
                        Log.d("FirebaseApp", "Notifying background state change listeners.");
                        Iterator it2 = fVar.f13789i.iterator();
                        while (it2.hasNext()) {
                            ((a) it2.next()).a(z10);
                        }
                    }
                }
            }
        }
    }

    /* compiled from: FirebaseApp.java */
    /* loaded from: classes2.dex */
    public static class c extends BroadcastReceiver {

        /* renamed from: b, reason: collision with root package name */
        public static final AtomicReference<c> f13792b = new AtomicReference<>();

        /* renamed from: a, reason: collision with root package name */
        public final Context f13793a;

        public c(Context context) {
            this.f13793a = context;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            synchronized (f.f13780k) {
                Iterator it = ((g.e) f.f13781l.values()).iterator();
                while (it.hasNext()) {
                    ((f) it.next()).g();
                }
            }
            this.f13793a.unregisterReceiver(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00c0 A[LOOP:0: B:10:0x00ba->B:12:0x00c0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0075  */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public f(Context context, h hVar, String str) {
        Bundle bundle;
        ?? arrayList;
        Iterator it;
        ArrayList arrayList2;
        a aVar;
        PackageManager packageManager;
        int i10 = 0;
        this.f13782a = context;
        r.f(str);
        this.f13783b = str;
        this.f13784c = hVar;
        fe.a aVar2 = FirebaseInitProvider.f10122a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList arrayList3 = new ArrayList();
        try {
            packageManager = context.getPackageManager();
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (packageManager == null) {
            Log.w("ComponentDiscovery", "Context has no PackageManager.");
        } else {
            ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) ComponentDiscoveryService.class), 128);
            if (serviceInfo == null) {
                Log.w("ComponentDiscovery", ComponentDiscoveryService.class + " has no service info.");
            } else {
                bundle = serviceInfo.metaData;
                if (bundle != null) {
                    Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
                    arrayList = Collections.emptyList();
                } else {
                    arrayList = new ArrayList();
                    for (String str2 : bundle.keySet()) {
                        if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str2)) && str2.startsWith("com.google.firebase.components:")) {
                            arrayList.add(str2.substring(31));
                        }
                    }
                }
                it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList3.add(new re.c((String) it.next(), i10));
                }
                Trace.endSection();
                Trace.beginSection("Runtime");
                n nVar = n.INSTANCE;
                ArrayList arrayList4 = new ArrayList();
                arrayList2 = new ArrayList();
                arrayList4.addAll(arrayList3);
                final FirebaseCommonRegistrar firebaseCommonRegistrar = new FirebaseCommonRegistrar();
                arrayList4.add(new fg.b() { // from class: re.h
                    @Override // fg.b
                    public final Object get() {
                        return ComponentRegistrar.this;
                    }
                });
                final ExecutorsRegistrar executorsRegistrar = new ExecutorsRegistrar();
                arrayList4.add(new fg.b() { // from class: re.h
                    @Override // fg.b
                    public final Object get() {
                        return ComponentRegistrar.this;
                    }
                });
                arrayList2.add(re.a.c(context, Context.class, new Class[0]));
                arrayList2.add(re.a.c(this, f.class, new Class[0]));
                arrayList2.add(re.a.c(hVar, h.class, new Class[0]));
                ih.b bVar = new ih.b();
                if (r0.m.a(context) && FirebaseInitProvider.f10123b.get()) {
                    arrayList2.add(re.a.c(aVar2, i.class, new Class[0]));
                }
                re.i iVar = new re.i(nVar, arrayList4, arrayList2, bVar);
                this.f13785d = iVar;
                Trace.endSection();
                this.f13788g = new m<>(new d(this, context));
                this.h = iVar.e(of.b.class);
                aVar = new a() { // from class: fe.e
                    @Override // fe.f.a
                    public final void a(boolean z10) {
                        f fVar = f.this;
                        if (!z10) {
                            fVar.h.get().c();
                        } else {
                            fVar.getClass();
                        }
                    }
                };
                a();
                if (this.f13786e.get() && com.google.android.gms.common.api.internal.b.f8514e.f8515a.get()) {
                    aVar.a(true);
                }
                this.f13789i.add(aVar);
                Trace.endSection();
            }
        }
        bundle = null;
        if (bundle != null) {
        }
        it = arrayList.iterator();
        while (it.hasNext()) {
        }
        Trace.endSection();
        Trace.beginSection("Runtime");
        n nVar2 = n.INSTANCE;
        ArrayList arrayList42 = new ArrayList();
        arrayList2 = new ArrayList();
        arrayList42.addAll(arrayList3);
        final ComponentRegistrar firebaseCommonRegistrar2 = new FirebaseCommonRegistrar();
        arrayList42.add(new fg.b() { // from class: re.h
            @Override // fg.b
            public final Object get() {
                return ComponentRegistrar.this;
            }
        });
        final ComponentRegistrar executorsRegistrar2 = new ExecutorsRegistrar();
        arrayList42.add(new fg.b() { // from class: re.h
            @Override // fg.b
            public final Object get() {
                return ComponentRegistrar.this;
            }
        });
        arrayList2.add(re.a.c(context, Context.class, new Class[0]));
        arrayList2.add(re.a.c(this, f.class, new Class[0]));
        arrayList2.add(re.a.c(hVar, h.class, new Class[0]));
        ih.b bVar2 = new ih.b();
        if (r0.m.a(context)) {
            arrayList2.add(re.a.c(aVar2, i.class, new Class[0]));
        }
        re.i iVar2 = new re.i(nVar2, arrayList42, arrayList2, bVar2);
        this.f13785d = iVar2;
        Trace.endSection();
        this.f13788g = new m<>(new d(this, context));
        this.h = iVar2.e(of.b.class);
        aVar = new a() { // from class: fe.e
            @Override // fe.f.a
            public final void a(boolean z10) {
                f fVar = f.this;
                if (!z10) {
                    fVar.h.get().c();
                } else {
                    fVar.getClass();
                }
            }
        };
        a();
        if (this.f13786e.get()) {
            aVar.a(true);
        }
        this.f13789i.add(aVar);
        Trace.endSection();
    }

    public static ArrayList c() {
        ArrayList arrayList = new ArrayList();
        synchronized (f13780k) {
            Iterator it = ((g.e) f13781l.values()).iterator();
            while (it.hasNext()) {
                f fVar = (f) it.next();
                fVar.a();
                arrayList.add(fVar.f13783b);
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public static f d() {
        f fVar;
        synchronized (f13780k) {
            fVar = (f) f13781l.getOrDefault("[DEFAULT]", null);
            if (fVar != null) {
                fVar.h.get().c();
            } else {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + mb.i.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public static f e(@NonNull String str) {
        f fVar;
        String str2;
        synchronized (f13780k) {
            fVar = (f) f13781l.getOrDefault(str.trim(), null);
            if (fVar != null) {
                fVar.h.get().c();
            } else {
                ArrayList c10 = c();
                if (c10.isEmpty()) {
                    str2 = "";
                } else {
                    str2 = "Available app names: " + TextUtils.join(", ", c10);
                }
                throw new IllegalStateException(String.format("FirebaseApp with name %s doesn't exist. %s", str, str2));
            }
        }
        return fVar;
    }

    public static f h(@NonNull Context context) {
        synchronized (f13780k) {
            if (f13781l.containsKey("[DEFAULT]")) {
                return d();
            }
            h a10 = h.a(context);
            if (a10 == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return i(context, a10);
        }
    }

    @NonNull
    public static f i(@NonNull Context context, @NonNull h hVar) {
        f fVar;
        boolean z10;
        AtomicReference<b> atomicReference = b.f13791a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference<b> atomicReference2 = b.f13791a;
            if (atomicReference2.get() == null) {
                b bVar = new b();
                while (true) {
                    if (atomicReference2.compareAndSet(null, bVar)) {
                        z10 = true;
                        break;
                    }
                    if (atomicReference2.get() != null) {
                        z10 = false;
                        break;
                    }
                }
                if (z10) {
                    com.google.android.gms.common.api.internal.b.b(application);
                    com.google.android.gms.common.api.internal.b.f8514e.a(bVar);
                }
            }
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f13780k) {
            w.b bVar2 = f13781l;
            r.l("FirebaseApp name [DEFAULT] already exists!", true ^ bVar2.containsKey("[DEFAULT]"));
            r.k(context, "Application context cannot be null.");
            fVar = new f(context, hVar, "[DEFAULT]");
            bVar2.put("[DEFAULT]", fVar);
        }
        fVar.g();
        return fVar;
    }

    public final void a() {
        r.l("FirebaseApp was deleted", !this.f13787f.get());
    }

    public final <T> T b(Class<T> cls) {
        a();
        return (T) this.f13785d.a(cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        fVar.a();
        return this.f13783b.equals(fVar.f13783b);
    }

    public final String f() {
        String encodeToString;
        StringBuilder sb2 = new StringBuilder();
        a();
        byte[] bytes = this.f13783b.getBytes(Charset.defaultCharset());
        String str = null;
        if (bytes == null) {
            encodeToString = null;
        } else {
            encodeToString = Base64.encodeToString(bytes, 11);
        }
        sb2.append(encodeToString);
        sb2.append("+");
        a();
        byte[] bytes2 = this.f13784c.f13795b.getBytes(Charset.defaultCharset());
        if (bytes2 != null) {
            str = Base64.encodeToString(bytes2, 11);
        }
        sb2.append(str);
        return sb2.toString();
    }

    public final void g() {
        HashMap hashMap;
        boolean z10 = true;
        if (!r0.m.a(this.f13782a)) {
            StringBuilder sb2 = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            a();
            sb2.append(this.f13783b);
            Log.i("FirebaseApp", sb2.toString());
            Context context = this.f13782a;
            AtomicReference<c> atomicReference = c.f13792b;
            if (atomicReference.get() == null) {
                c cVar = new c(context);
                while (true) {
                    if (atomicReference.compareAndSet(null, cVar)) {
                        break;
                    } else if (atomicReference.get() != null) {
                        z10 = false;
                        break;
                    }
                }
                if (z10) {
                    context.registerReceiver(cVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                    return;
                }
                return;
            }
            return;
        }
        StringBuilder sb3 = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
        a();
        sb3.append(this.f13783b);
        Log.i("FirebaseApp", sb3.toString());
        re.i iVar = this.f13785d;
        a();
        boolean equals = "[DEFAULT]".equals(this.f13783b);
        AtomicReference<Boolean> atomicReference2 = iVar.f29638f;
        Boolean valueOf = Boolean.valueOf(equals);
        while (true) {
            if (atomicReference2.compareAndSet(null, valueOf)) {
                break;
            } else if (atomicReference2.get() != null) {
                z10 = false;
                break;
            }
        }
        if (z10) {
            synchronized (iVar) {
                hashMap = new HashMap(iVar.f29633a);
            }
            iVar.i(hashMap, equals);
        }
        this.h.get().c();
    }

    public final int hashCode() {
        return this.f13783b.hashCode();
    }

    public final boolean j() {
        boolean z10;
        a();
        kg.a aVar = this.f13788g.get();
        synchronized (aVar) {
            z10 = aVar.f20849b;
        }
        return z10;
    }

    public final String toString() {
        p.a aVar = new p.a(this);
        aVar.a(this.f13783b, "name");
        aVar.a(this.f13784c, "options");
        return aVar.toString();
    }
}
