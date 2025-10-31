package n4;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import n4.f;
import n4.g;
import n4.i;
import org.jetbrains.annotations.NotNull;

/* compiled from: MultiInstanceInvalidationClient.kt */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f24021a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final i f24022b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final Executor f24023c;

    /* renamed from: d, reason: collision with root package name */
    public int f24024d;

    /* renamed from: e, reason: collision with root package name */
    public i.c f24025e;

    /* renamed from: f, reason: collision with root package name */
    public g f24026f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final b f24027g;

    @NotNull
    public final AtomicBoolean h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final androidx.activity.e f24028i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final androidx.activity.n f24029j;

    /* compiled from: MultiInstanceInvalidationClient.kt */
    /* loaded from: classes.dex */
    public static final class a extends i.c {
        public a(String[] strArr) {
            super(strArr);
        }

        @Override // n4.i.c
        public final void a(@NotNull Set<String> tables) {
            Intrinsics.checkNotNullParameter(tables, "tables");
            k kVar = k.this;
            if (kVar.h.get()) {
                return;
            }
            try {
                g gVar = kVar.f24026f;
                if (gVar != null) {
                    int i10 = kVar.f24024d;
                    Object[] array = tables.toArray(new String[0]);
                    Intrinsics.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                    gVar.S(i10, (String[]) array);
                }
            } catch (RemoteException e10) {
                Log.w("ROOM", "Cannot broadcast invalidation", e10);
            }
        }
    }

    /* compiled from: MultiInstanceInvalidationClient.kt */
    /* loaded from: classes.dex */
    public static final class b extends f.a {

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int f24031b = 0;

        public b() {
        }

        @Override // n4.f
        public final void m(@NotNull String[] tables) {
            Intrinsics.checkNotNullParameter(tables, "tables");
            k kVar = k.this;
            kVar.f24023c.execute(new i.q(10, kVar, tables));
        }
    }

    /* compiled from: MultiInstanceInvalidationClient.kt */
    /* loaded from: classes.dex */
    public static final class c implements ServiceConnection {
        public c() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(@NotNull ComponentName name, @NotNull IBinder service) {
            g c0322a;
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(service, "service");
            int i10 = g.a.f23996a;
            if (service == null) {
                c0322a = null;
            } else {
                IInterface queryLocalInterface = service.queryLocalInterface("androidx.room.IMultiInstanceInvalidationService");
                if (queryLocalInterface != null && (queryLocalInterface instanceof g)) {
                    c0322a = (g) queryLocalInterface;
                } else {
                    c0322a = new g.a.C0322a(service);
                }
            }
            k kVar = k.this;
            kVar.f24026f = c0322a;
            kVar.f24023c.execute(kVar.f24028i);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(@NotNull ComponentName name) {
            Intrinsics.checkNotNullParameter(name, "name");
            k kVar = k.this;
            kVar.f24023c.execute(kVar.f24029j);
            kVar.f24026f = null;
        }
    }

    public k(@NotNull Context context, @NotNull String name, @NotNull Intent serviceIntent, @NotNull i invalidationTracker, @NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(serviceIntent, "serviceIntent");
        Intrinsics.checkNotNullParameter(invalidationTracker, "invalidationTracker");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.f24021a = name;
        this.f24022b = invalidationTracker;
        this.f24023c = executor;
        Context applicationContext = context.getApplicationContext();
        this.f24027g = new b();
        this.h = new AtomicBoolean(false);
        c cVar = new c();
        this.f24028i = new androidx.activity.e(this, 10);
        this.f24029j = new androidx.activity.n(this, 4);
        Object[] array = invalidationTracker.f24002d.keySet().toArray(new String[0]);
        Intrinsics.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        a aVar = new a((String[]) array);
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f24025e = aVar;
        applicationContext.bindService(serviceIntent, cVar, 1);
    }
}
