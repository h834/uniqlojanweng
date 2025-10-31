package n5;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q5.m;

/* compiled from: NetworkStateTracker.kt */
/* loaded from: classes.dex */
public final class h extends f<l5.c> {

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final ConnectivityManager f24092f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final a f24093g;

    /* compiled from: NetworkStateTracker.kt */
    /* loaded from: classes.dex */
    public static final class a extends ConnectivityManager.NetworkCallback {
        public a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onCapabilitiesChanged(@NotNull Network network, @NotNull NetworkCapabilities capabilities) {
            Intrinsics.checkNotNullParameter(network, "network");
            Intrinsics.checkNotNullParameter(capabilities, "capabilities");
            g5.l.d().a(i.f24095a, "Network capabilities changed: " + capabilities);
            h hVar = h.this;
            hVar.b(i.a(hVar.f24092f));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(@NotNull Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            g5.l.d().a(i.f24095a, "Network connection lost");
            h hVar = h.this;
            hVar.b(i.a(hVar.f24092f));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(@NotNull Context context, @NotNull s5.b taskExecutor) {
        super(context, taskExecutor);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        Object systemService = this.f24087b.getSystemService("connectivity");
        Intrinsics.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f24092f = (ConnectivityManager) systemService;
        this.f24093g = new a();
    }

    @Override // n5.f
    public final l5.c a() {
        return i.a(this.f24092f);
    }

    @Override // n5.f
    public final void c() {
        try {
            g5.l.d().a(i.f24095a, "Registering network callback");
            m.a(this.f24092f, this.f24093g);
        } catch (IllegalArgumentException e10) {
            g5.l.d().c(i.f24095a, "Received exception while registering network callback", e10);
        } catch (SecurityException e11) {
            g5.l.d().c(i.f24095a, "Received exception while registering network callback", e11);
        }
    }

    @Override // n5.f
    public final void d() {
        try {
            g5.l.d().a(i.f24095a, "Unregistering network callback");
            q5.k.c(this.f24092f, this.f24093g);
        } catch (IllegalArgumentException e10) {
            g5.l.d().c(i.f24095a, "Received exception while unregistering network callback", e10);
        } catch (SecurityException e11) {
            g5.l.d().c(i.f24095a, "Received exception while unregistering network callback", e11);
        }
    }
}
