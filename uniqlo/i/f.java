package i;

import android.app.LocaleManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.Log;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppLocalesMetadataHolderService;
import androidx.appcompat.widget.Toolbar;
import i.g;
import i.r;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import m.a;

/* compiled from: AppCompatDelegate.java */
/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final r.a f16593a = new r.a(new r.b());

    /* renamed from: b, reason: collision with root package name */
    public static final int f16594b = -100;

    /* renamed from: c, reason: collision with root package name */
    public static r0.h f16595c = null;

    /* renamed from: d, reason: collision with root package name */
    public static r0.h f16596d = null;

    /* renamed from: e, reason: collision with root package name */
    public static Boolean f16597e = null;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f16598f = false;

    /* renamed from: i, reason: collision with root package name */
    public static final w.d<WeakReference<f>> f16599i = new w.d<>();

    /* renamed from: p, reason: collision with root package name */
    public static final Object f16600p = new Object();

    /* renamed from: q, reason: collision with root package name */
    public static final Object f16601q = new Object();

    /* compiled from: AppCompatDelegate.java */
    /* loaded from: classes.dex */
    public static class a {
        public static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    /* compiled from: AppCompatDelegate.java */
    /* loaded from: classes.dex */
    public static class b {
        public static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        public static void b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    public static boolean m(Context context) {
        if (f16597e == null) {
            try {
                int i10 = AppLocalesMetadataHolderService.f2130a;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) AppLocalesMetadataHolderService.class), AppLocalesMetadataHolderService.a.a() | 128).metaData;
                if (bundle != null) {
                    f16597e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f16597e = Boolean.FALSE;
            }
        }
        return f16597e.booleanValue();
    }

    public static void v(@NonNull f fVar) {
        synchronized (f16600p) {
            Iterator<WeakReference<f>> it = f16599i.iterator();
            while (it.hasNext()) {
                f fVar2 = it.next().get();
                if (fVar2 == fVar || fVar2 == null) {
                    it.remove();
                }
            }
        }
    }

    public abstract void A(Toolbar toolbar);

    public abstract void C(CharSequence charSequence);

    public abstract m.a D(@NonNull a.InterfaceC0305a interfaceC0305a);

    public abstract void c(View view, ViewGroup.LayoutParams layoutParams);

    public abstract <T extends View> T e(int i10);

    public Context f() {
        return null;
    }

    public abstract g.b g();

    public int h() {
        return -100;
    }

    public abstract MenuInflater i();

    public abstract i.a j();

    public abstract void k();

    public abstract void l();

    public abstract void n(Configuration configuration);

    public abstract void o();

    public abstract void p();

    public abstract void q();

    public abstract void r();

    public abstract void s();

    public abstract void t();

    public abstract void u();

    public abstract boolean w(int i10);

    public abstract void x(int i10);

    public abstract void y(View view);

    public abstract void z(View view, ViewGroup.LayoutParams layoutParams);

    public void B(int i10) {
    }

    @NonNull
    public Context d(@NonNull Context context) {
        return context;
    }
}
