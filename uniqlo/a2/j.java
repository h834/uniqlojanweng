package a2;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Bundle;
import android.util.JsonReader;
import androidx.media3.common.d;
import androidx.media3.common.i;
import androidx.media3.common.k;
import androidx.media3.exoplayer.drm.c;
import androidx.media3.exoplayer.source.p;
import b3.j;
import bf.a;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import d2.j;
import d2.y;
import ir.a;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import la.p;
import m3.g;
import re.r;
import wq.s;
import xd.n0;
import zg.f;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class j implements d.a, d2.e, c.b, j.a.InterfaceC0072a, g.a, s, p.a, f.a, a.InterfaceC0075a, fq.c, re.d, j.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f152a;

    public /* synthetic */ j(int i10) {
        this.f152a = i10;
    }

    @Override // d2.e
    public void accept(Object obj) {
        ((p.b) obj).f5172b.a();
    }

    @Override // la.p.a, fq.c, ba.g
    public Object apply(Object obj) {
        switch (this.f152a) {
            case 13:
                ba.c cVar = la.p.f22380f;
                return (List) la.p.n0(((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new b(12));
            case 14:
                ba.c cVar2 = la.p.f22380f;
                throw new SynchronizationException("Timed out while trying to acquire the lock.", (Throwable) obj);
            default:
                return ((rh.a) obj).I();
        }
    }

    @Override // b3.j.a.InterfaceC0072a
    public Constructor b() {
        int[] iArr = b3.j.f6513b;
        if (!Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", new Class[0]).invoke(null, new Object[0]))) {
            return null;
        }
        return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(b3.n.class).getConstructor(Integer.TYPE);
    }

    @Override // bf.a.InterfaceC0075a
    public Object c(JsonReader jsonReader) {
        switch (this.f152a) {
            case 16:
                return bf.a.b(jsonReader);
            default:
                return bf.a.a(jsonReader);
        }
    }

    @Override // zg.f.a
    public String d(Context context) {
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
            return "tv";
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            return "watch";
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return "auto";
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
            return "embedded";
        }
        return "";
    }

    @Override // androidx.media3.common.d.a
    public androidx.media3.common.d e(Bundle bundle) {
        n0 a10;
        switch (this.f152a) {
            case 0:
                i.a aVar = new i.a();
                if (bundle != null) {
                    ClassLoader classLoader = d2.a.class.getClassLoader();
                    int i10 = y.f11361a;
                    bundle.setClassLoader(classLoader);
                }
                String string = bundle.getString(androidx.media3.common.i.R);
                androidx.media3.common.i iVar = androidx.media3.common.i.Q;
                String str = iVar.f3962a;
                if (string == null) {
                    string = str;
                }
                aVar.f3979a = string;
                String string2 = bundle.getString(androidx.media3.common.i.S);
                if (string2 == null) {
                    string2 = iVar.f3963b;
                }
                aVar.f3980b = string2;
                String string3 = bundle.getString(androidx.media3.common.i.T);
                if (string3 == null) {
                    string3 = iVar.f3964c;
                }
                aVar.f3981c = string3;
                aVar.f3982d = bundle.getInt(androidx.media3.common.i.U, iVar.f3965d);
                aVar.f3983e = bundle.getInt(androidx.media3.common.i.V, iVar.f3966e);
                aVar.f3984f = bundle.getInt(androidx.media3.common.i.W, iVar.f3967f);
                aVar.f3985g = bundle.getInt(androidx.media3.common.i.X, iVar.f3968i);
                String string4 = bundle.getString(androidx.media3.common.i.Y);
                if (string4 == null) {
                    string4 = iVar.f3970q;
                }
                aVar.h = string4;
                androidx.media3.common.m mVar = (androidx.media3.common.m) bundle.getParcelable(androidx.media3.common.i.Z);
                if (mVar == null) {
                    mVar = iVar.f3971r;
                }
                aVar.f3986i = mVar;
                String string5 = bundle.getString(androidx.media3.common.i.f3940a0);
                if (string5 == null) {
                    string5 = iVar.f3972s;
                }
                aVar.f3987j = string5;
                String string6 = bundle.getString(androidx.media3.common.i.f3941b0);
                if (string6 == null) {
                    string6 = iVar.f3973t;
                }
                aVar.f3988k = string6;
                aVar.f3989l = bundle.getInt(androidx.media3.common.i.f3942c0, iVar.u);
                ArrayList arrayList = new ArrayList();
                int i11 = 0;
                while (true) {
                    byte[] byteArray = bundle.getByteArray(androidx.media3.common.i.d(i11));
                    if (byteArray == null) {
                        aVar.f3990m = arrayList;
                        aVar.f3991n = (androidx.media3.common.g) bundle.getParcelable(androidx.media3.common.i.e0);
                        aVar.f3992o = bundle.getLong(androidx.media3.common.i.f3944f0, iVar.f3976x);
                        aVar.f3993p = bundle.getInt(androidx.media3.common.i.g0, iVar.f3977y);
                        aVar.f3994q = bundle.getInt(androidx.media3.common.i.f3945h0, iVar.f3978z);
                        aVar.f3995r = bundle.getFloat(androidx.media3.common.i.f3946i0, iVar.A);
                        aVar.f3996s = bundle.getInt(androidx.media3.common.i.f3947j0, iVar.B);
                        aVar.f3997t = bundle.getFloat(androidx.media3.common.i.f3948k0, iVar.C);
                        aVar.u = bundle.getByteArray(androidx.media3.common.i.f3949l0);
                        aVar.f3998v = bundle.getInt(androidx.media3.common.i.f3950m0, iVar.E);
                        Bundle bundle2 = bundle.getBundle(androidx.media3.common.i.f3951n0);
                        if (bundle2 != null) {
                            aVar.f3999w = (androidx.media3.common.e) androidx.media3.common.e.f3919r.e(bundle2);
                        }
                        aVar.f4000x = bundle.getInt(androidx.media3.common.i.f3952o0, iVar.G);
                        aVar.f4001y = bundle.getInt(androidx.media3.common.i.f3953p0, iVar.H);
                        aVar.f4002z = bundle.getInt(androidx.media3.common.i.f3954q0, iVar.I);
                        aVar.A = bundle.getInt(androidx.media3.common.i.f3955r0, iVar.J);
                        aVar.B = bundle.getInt(androidx.media3.common.i.f3956s0, iVar.K);
                        aVar.C = bundle.getInt(androidx.media3.common.i.f3957t0, iVar.L);
                        aVar.D = bundle.getInt(androidx.media3.common.i.f3959v0, iVar.M);
                        aVar.E = bundle.getInt(androidx.media3.common.i.f3960w0, iVar.N);
                        aVar.F = bundle.getInt(androidx.media3.common.i.f3958u0, iVar.O);
                        return new androidx.media3.common.i(aVar);
                    }
                    arrayList.add(byteArray);
                    i11++;
                }
            case 1:
                k.h.a aVar2 = new k.h.a();
                aVar2.f4093a = (Uri) bundle.getParcelable(k.h.f4087d);
                aVar2.f4094b = bundle.getString(k.h.f4088e);
                aVar2.f4095c = bundle.getBundle(k.h.f4089f);
                return new k.h(aVar2);
            default:
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(c2.b.f7060c);
                if (parcelableArrayList == null) {
                    a10 = n0.f35468e;
                } else {
                    a10 = d2.a.a(c2.a.R, parcelableArrayList);
                }
                return new c2.b(bundle.getLong(c2.b.f7061d), a10);
        }
    }

    @Override // re.d
    public Object g(r rVar) {
        switch (this.f152a) {
            case 0:
                return FirebaseSessionsRegistrar.d(rVar);
            default:
                return FirebaseSessionsRegistrar.f(rVar);
        }
    }

    @Override // wq.s
    public void h(a.C0246a it) {
        Intrinsics.checkNotNullParameter(it, "it");
    }

    @Override // d2.j.a
    public void invoke(Object obj) {
        switch (this.f152a) {
            case 0:
                ((i2.b) obj).getClass();
                return;
            default:
                ((i2.b) obj).getClass();
                return;
        }
    }

    @Override // androidx.media3.exoplayer.drm.c.b
    public void a() {
    }
}
