package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.browser.customtabs.CustomTabsService;
import b.b;
import java.util.NoSuchElementException;
import s.c;
import w.h;

/* loaded from: classes.dex */
public abstract class CustomTabsService extends Service {

    /* renamed from: a, reason: collision with root package name */
    public final h<IBinder, IBinder.DeathRecipient> f2770a = new h<>();

    /* renamed from: b, reason: collision with root package name */
    public final a f2771b = new a();

    /* loaded from: classes.dex */
    public class a extends b {
        public a() {
        }

        public static PendingIntent H(Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("android.support.customtabs.extra.SESSION_ID");
            bundle.remove("android.support.customtabs.extra.SESSION_ID");
            return pendingIntent;
        }

        public final boolean Z(@NonNull b.a aVar, PendingIntent pendingIntent) {
            final c cVar = new c(aVar, pendingIntent);
            try {
                IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: s.b
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() {
                        IBinder asBinder;
                        CustomTabsService.a aVar2 = CustomTabsService.a.this;
                        c cVar2 = cVar;
                        CustomTabsService customTabsService = CustomTabsService.this;
                        customTabsService.getClass();
                        try {
                            synchronized (customTabsService.f2770a) {
                                b.a aVar3 = cVar2.f30228a;
                                if (aVar3 == null) {
                                    asBinder = null;
                                } else {
                                    asBinder = aVar3.asBinder();
                                }
                                if (asBinder != null) {
                                    asBinder.unlinkToDeath(customTabsService.f2770a.getOrDefault(asBinder, null), 0);
                                    customTabsService.f2770a.remove(asBinder);
                                }
                            }
                        } catch (NoSuchElementException unused) {
                        }
                    }
                };
                synchronized (CustomTabsService.this.f2770a) {
                    aVar.asBinder().linkToDeath(deathRecipient, 0);
                    CustomTabsService.this.f2770a.put(aVar.asBinder(), deathRecipient);
                }
                return CustomTabsService.this.c();
            } catch (RemoteException unused) {
                return false;
            }
        }
    }

    public abstract Bundle a();

    public abstract boolean b();

    public abstract boolean c();

    public abstract int d();

    public abstract boolean e();

    public abstract boolean f();

    public abstract boolean g();

    public abstract boolean h();

    public abstract boolean i();

    @Override // android.app.Service
    @NonNull
    public final IBinder onBind(Intent intent) {
        return this.f2771b;
    }
}
