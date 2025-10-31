package d2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.telephony.TelephonyManager;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: NetworkTypeObserver.java */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: e, reason: collision with root package name */
    public static o f11330e;

    /* renamed from: a, reason: collision with root package name */
    public final Handler f11331a = new Handler(Looper.getMainLooper());

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList<WeakReference<a>> f11332b = new CopyOnWriteArrayList<>();

    /* renamed from: c, reason: collision with root package name */
    public final Object f11333c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public int f11334d = 0;

    /* compiled from: NetworkTypeObserver.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(int i10);
    }

    /* compiled from: NetworkTypeObserver.java */
    /* loaded from: classes.dex */
    public final class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            int i10;
            int i11;
            o oVar;
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
                try {
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    i10 = 1;
                    if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                        int type = activeNetworkInfo.getType();
                        if (type != 0) {
                            if (type != 1) {
                                if (type != 4 && type != 5) {
                                    if (type != 6) {
                                        i10 = type != 9 ? 8 : 7;
                                    }
                                    i10 = 5;
                                }
                            }
                            i10 = 2;
                        }
                        switch (activeNetworkInfo.getSubtype()) {
                            case 1:
                            case 2:
                                i10 = 3;
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 14:
                            case 15:
                            case 17:
                                i10 = 4;
                                break;
                            case 13:
                                i10 = 5;
                                break;
                            case 16:
                            case 19:
                            default:
                                i10 = 6;
                                break;
                            case 18:
                                i10 = 2;
                                break;
                            case 20:
                                if (y.f11361a >= 29) {
                                    i10 = 9;
                                    break;
                                }
                                break;
                        }
                    }
                } catch (SecurityException unused) {
                }
                i11 = y.f11361a;
                oVar = o.this;
                if (i11 < 31 && i10 == 5) {
                    try {
                        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                        telephonyManager.getClass();
                        n nVar = new n(oVar);
                        m.g(telephonyManager, context.getMainExecutor(), nVar);
                        bd.f.i(telephonyManager, nVar);
                        return;
                    } catch (RuntimeException unused2) {
                        o.a(oVar, 5);
                        return;
                    }
                }
                o.a(oVar, i10);
            }
            i10 = 0;
            i11 = y.f11361a;
            oVar = o.this;
            if (i11 < 31) {
            }
            o.a(oVar, i10);
        }
    }

    public o(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new b(), intentFilter);
    }

    public static void a(o oVar, int i10) {
        synchronized (oVar.f11333c) {
            if (oVar.f11334d != i10) {
                oVar.f11334d = i10;
                Iterator<WeakReference<a>> it = oVar.f11332b.iterator();
                while (it.hasNext()) {
                    WeakReference<a> next = it.next();
                    a aVar = next.get();
                    if (aVar != null) {
                        aVar.a(i10);
                    } else {
                        oVar.f11332b.remove(next);
                    }
                }
            }
        }
    }

    public static synchronized o b(Context context) {
        o oVar;
        synchronized (o.class) {
            if (f11330e == null) {
                f11330e = new o(context);
            }
            oVar = f11330e;
        }
        return oVar;
    }
}
