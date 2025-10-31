package a2;

import ag.z;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.util.JsonReader;
import androidx.media3.common.d;
import androidx.media3.common.l;
import androidx.media3.common.p;
import androidx.media3.common.q;
import androidx.media3.common.t;
import androidx.media3.common.u;
import b3.j;
import bf.a;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.messaging.s;
import d2.j;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;
import la.p;
import mp.t;
import zg.f;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class k implements d.a, j.a, j.a.InterfaceC0072a, p.a, TextInputLayout.e, f.a, re.e, a.InterfaceC0075a, fq.a, fq.c, fq.d, ba.g, SuccessContinuation {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f153a;

    public /* synthetic */ k(int i10) {
        this.f153a = i10;
    }

    @Override // re.e
    public final List a(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // la.p.a, fq.c, ba.g
    public final Object apply(Object obj) {
        switch (this.f153a) {
            case 9:
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            case 17:
                qh.c cVar = (qh.c) obj;
                int i10 = z.a.f988a[cVar.G().K().ordinal()];
                if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4) {
                    t.z("Filtering non-displayable message");
                    return mq.d.f23617a;
                }
                return bq.i.e(cVar);
            case 18:
                return kq.b.f21861a;
            default:
                lg.b bVar = (lg.b) obj;
                bVar.getClass();
                mf.g gVar = s.f10060a;
                gVar.getClass();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    gVar.a(bVar, byteArrayOutputStream);
                } catch (IOException unused) {
                }
                return byteArrayOutputStream.toByteArray();
        }
    }

    @Override // b3.j.a.InterfaceC0072a
    public final Constructor b() {
        int[] iArr = b3.j.f6513b;
        return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(b3.n.class).getConstructor(new Class[0]);
    }

    @Override // bf.a.InterfaceC0075a
    public final Object c(JsonReader jsonReader) {
        switch (this.f153a) {
            case 14:
                return bf.a.g(jsonReader);
            default:
                return bf.a.a(jsonReader);
        }
    }

    @Override // zg.f.a
    public final String d(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        if (installerPackageName != null) {
            return FirebaseCommonRegistrar.a(installerPackageName);
        }
        return "";
    }

    @Override // androidx.media3.common.d.a
    public final androidx.media3.common.d e(Bundle bundle) {
        boolean z10;
        Integer num;
        Bundle bundle2;
        Bundle bundle3;
        androidx.media3.common.a aVar;
        switch (this.f153a) {
            case 0:
                if (bundle.getInt(q.f4195a, -1) == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                ac.g.c(z10);
                if (bundle.getBoolean(androidx.media3.common.j.f4003e, false)) {
                    return new androidx.media3.common.j(bundle.getBoolean(androidx.media3.common.j.f4004f, false));
                }
                return new androidx.media3.common.j();
            case 1:
                l.a aVar2 = new l.a();
                aVar2.f4150a = bundle.getCharSequence(androidx.media3.common.l.R);
                aVar2.f4151b = bundle.getCharSequence(androidx.media3.common.l.S);
                aVar2.f4152c = bundle.getCharSequence(androidx.media3.common.l.T);
                aVar2.f4153d = bundle.getCharSequence(androidx.media3.common.l.U);
                aVar2.f4154e = bundle.getCharSequence(androidx.media3.common.l.V);
                aVar2.f4155f = bundle.getCharSequence(androidx.media3.common.l.W);
                aVar2.f4156g = bundle.getCharSequence(androidx.media3.common.l.X);
                byte[] byteArray = bundle.getByteArray(androidx.media3.common.l.f4110a0);
                String str = androidx.media3.common.l.f4127t0;
                byte[] bArr = null;
                if (bundle.containsKey(str)) {
                    num = Integer.valueOf(bundle.getInt(str));
                } else {
                    num = null;
                }
                if (byteArray != null) {
                    bArr = (byte[]) byteArray.clone();
                }
                aVar2.f4158j = bArr;
                aVar2.f4159k = num;
                aVar2.f4160l = (Uri) bundle.getParcelable(androidx.media3.common.l.f4111b0);
                aVar2.f4171x = bundle.getCharSequence(androidx.media3.common.l.f4120m0);
                aVar2.f4172y = bundle.getCharSequence(androidx.media3.common.l.f4121n0);
                aVar2.f4173z = bundle.getCharSequence(androidx.media3.common.l.f4122o0);
                aVar2.C = bundle.getCharSequence(androidx.media3.common.l.f4125r0);
                aVar2.D = bundle.getCharSequence(androidx.media3.common.l.f4126s0);
                aVar2.E = bundle.getCharSequence(androidx.media3.common.l.f4128u0);
                aVar2.G = bundle.getBundle(androidx.media3.common.l.f4131x0);
                String str2 = androidx.media3.common.l.Y;
                if (bundle.containsKey(str2) && (bundle3 = bundle.getBundle(str2)) != null) {
                    aVar2.h = (q) q.f4196b.e(bundle3);
                }
                String str3 = androidx.media3.common.l.Z;
                if (bundle.containsKey(str3) && (bundle2 = bundle.getBundle(str3)) != null) {
                    aVar2.f4157i = (q) q.f4196b.e(bundle2);
                }
                String str4 = androidx.media3.common.l.f4112c0;
                if (bundle.containsKey(str4)) {
                    aVar2.f4161m = Integer.valueOf(bundle.getInt(str4));
                }
                String str5 = androidx.media3.common.l.f4113d0;
                if (bundle.containsKey(str5)) {
                    aVar2.f4162n = Integer.valueOf(bundle.getInt(str5));
                }
                String str6 = androidx.media3.common.l.e0;
                if (bundle.containsKey(str6)) {
                    aVar2.f4163o = Integer.valueOf(bundle.getInt(str6));
                }
                String str7 = androidx.media3.common.l.f4130w0;
                if (bundle.containsKey(str7)) {
                    aVar2.f4164p = Boolean.valueOf(bundle.getBoolean(str7));
                }
                String str8 = androidx.media3.common.l.f4114f0;
                if (bundle.containsKey(str8)) {
                    aVar2.f4165q = Boolean.valueOf(bundle.getBoolean(str8));
                }
                String str9 = androidx.media3.common.l.g0;
                if (bundle.containsKey(str9)) {
                    aVar2.f4166r = Integer.valueOf(bundle.getInt(str9));
                }
                String str10 = androidx.media3.common.l.f4115h0;
                if (bundle.containsKey(str10)) {
                    aVar2.f4167s = Integer.valueOf(bundle.getInt(str10));
                }
                String str11 = androidx.media3.common.l.f4116i0;
                if (bundle.containsKey(str11)) {
                    aVar2.f4168t = Integer.valueOf(bundle.getInt(str11));
                }
                String str12 = androidx.media3.common.l.f4117j0;
                if (bundle.containsKey(str12)) {
                    aVar2.u = Integer.valueOf(bundle.getInt(str12));
                }
                String str13 = androidx.media3.common.l.f4118k0;
                if (bundle.containsKey(str13)) {
                    aVar2.f4169v = Integer.valueOf(bundle.getInt(str13));
                }
                String str14 = androidx.media3.common.l.f4119l0;
                if (bundle.containsKey(str14)) {
                    aVar2.f4170w = Integer.valueOf(bundle.getInt(str14));
                }
                String str15 = androidx.media3.common.l.f4123p0;
                if (bundle.containsKey(str15)) {
                    aVar2.A = Integer.valueOf(bundle.getInt(str15));
                }
                String str16 = androidx.media3.common.l.f4124q0;
                if (bundle.containsKey(str16)) {
                    aVar2.B = Integer.valueOf(bundle.getInt(str16));
                }
                String str17 = androidx.media3.common.l.f4129v0;
                if (bundle.containsKey(str17)) {
                    aVar2.F = Integer.valueOf(bundle.getInt(str17));
                }
                return new androidx.media3.common.l(aVar2);
            case 2:
            default:
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(t2.s.f31463e);
                if (parcelableArrayList == null) {
                    return new t2.s(new u[0]);
                }
                return new t2.s((u[]) d2.a.a(u.f4239p, parcelableArrayList).toArray(new u[0]));
            case 3:
                int i10 = bundle.getInt(t.b.f4208p, 0);
                long j10 = bundle.getLong(t.b.f4209q, -9223372036854775807L);
                long j11 = bundle.getLong(t.b.f4210r, 0L);
                boolean z11 = bundle.getBoolean(t.b.f4211s, false);
                Bundle bundle4 = bundle.getBundle(t.b.f4212t);
                if (bundle4 != null) {
                    aVar = (androidx.media3.common.a) androidx.media3.common.a.u.e(bundle4);
                } else {
                    aVar = androidx.media3.common.a.f3872i;
                }
                androidx.media3.common.a aVar3 = aVar;
                t.b bVar = new t.b();
                bVar.h(null, null, i10, j10, j11, aVar3, z11);
                return bVar;
        }
    }

    @Override // d2.j.a
    public final void invoke(Object obj) {
        ((p.c) obj).W();
    }

    @Override // fq.a
    public final void run() {
        mp.t.z("Rate limiter client write success");
    }

    @Override // fq.d
    public final boolean test(Object obj) {
        return !((Boolean) obj).booleanValue();
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        switch (this.f153a) {
            case 21:
                return Tasks.forResult(null);
            default:
                return Tasks.forResult(null);
        }
    }
}
