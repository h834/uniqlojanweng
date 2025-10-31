package androidx.media;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import androidx.media.MediaBrowserServiceCompat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: MediaBrowserServiceCompat.java */
/* loaded from: classes.dex */
public final class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.i f3840a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f3841b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IBinder f3842c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.h f3843d;

    public d(MediaBrowserServiceCompat.h hVar, MediaBrowserServiceCompat.j jVar, String str, IBinder iBinder) {
        this.f3843d = hVar;
        this.f3840a = jVar;
        this.f3841b = str;
        this.f3842c = iBinder;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        IBinder a10 = ((MediaBrowserServiceCompat.j) this.f3840a).a();
        MediaBrowserServiceCompat.h hVar = this.f3843d;
        MediaBrowserServiceCompat.b orDefault = MediaBrowserServiceCompat.this.f3803d.getOrDefault(a10, null);
        String str = this.f3841b;
        if (orDefault == null) {
            Log.w("MBServiceCompat", "removeSubscription for callback that isn't registered id=" + str);
            return;
        }
        MediaBrowserServiceCompat.this.getClass();
        HashMap<String, List<u0.c<IBinder, Bundle>>> hashMap = orDefault.f3811e;
        IBinder iBinder = this.f3842c;
        boolean z10 = true;
        boolean z11 = false;
        if (iBinder == null) {
            if (hashMap.remove(str) != null) {
                if (z10) {
                    Log.w("MBServiceCompat", "removeSubscription called for " + str + " which is not subscribed");
                    return;
                }
                return;
            }
        } else {
            List<u0.c<IBinder, Bundle>> list = hashMap.get(str);
            if (list != null) {
                Iterator<u0.c<IBinder, Bundle>> it = list.iterator();
                while (it.hasNext()) {
                    if (iBinder == it.next().f31955a) {
                        it.remove();
                        z11 = true;
                    }
                }
                if (list.size() == 0) {
                    hashMap.remove(str);
                }
            }
        }
        z10 = z11;
        if (z10) {
        }
    }
}
