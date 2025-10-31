package a7;

import a7.c;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.j;

/* compiled from: DefaultConnectivityMonitor.java */
/* loaded from: classes.dex */
public final class e implements c {

    /* renamed from: a, reason: collision with root package name */
    public final Context f337a;

    /* renamed from: b, reason: collision with root package name */
    public final c.a f338b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f339c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f340d;

    /* renamed from: e, reason: collision with root package name */
    public final a f341e = new a();

    /* compiled from: DefaultConnectivityMonitor.java */
    /* loaded from: classes.dex */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(@NonNull Context context, Intent intent) {
            e eVar = e.this;
            boolean z10 = eVar.f339c;
            eVar.f339c = e.l(context);
            if (z10 != e.this.f339c) {
                if (Log.isLoggable("ConnectivityMonitor", 3)) {
                    Log.d("ConnectivityMonitor", "connectivity changed, isConnected: " + e.this.f339c);
                }
                e eVar2 = e.this;
                j.b bVar = (j.b) eVar2.f338b;
                if (eVar2.f339c) {
                    synchronized (com.bumptech.glide.j.this) {
                        bVar.f7912a.b();
                    }
                    return;
                }
                bVar.getClass();
            }
        }
    }

    public e(@NonNull Context context, @NonNull j.b bVar) {
        this.f337a = context.getApplicationContext();
        this.f338b = bVar;
    }

    public static boolean l(@NonNull Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        h7.j.b(connectivityManager);
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                return true;
            }
            return false;
        } catch (RuntimeException e10) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e10);
            }
            return true;
        }
    }

    @Override // a7.i
    public final void a() {
        if (!this.f340d) {
            Context context = this.f337a;
            this.f339c = l(context);
            try {
                context.registerReceiver(this.f341e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                this.f340d = true;
            } catch (SecurityException e10) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to register", e10);
                }
            }
        }
    }

    @Override // a7.i
    public final void g() {
        if (this.f340d) {
            this.f337a.unregisterReceiver(this.f341e);
            this.f340d = false;
        }
    }

    @Override // a7.i
    public final void c() {
    }
}
