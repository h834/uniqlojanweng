package a2;

import ae.a;
import af.f0;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Layout;
import android.util.Base64;
import android.util.JsonReader;
import androidx.media3.common.d;
import androidx.media3.common.k;
import androidx.media3.common.p;
import androidx.media3.common.q;
import androidx.media3.common.s;
import androidx.media3.common.u;
import androidx.media3.common.v;
import androidx.media3.exoplayer.drm.b;
import bf.a;
import c2.a;
import com.facebook.stetho.common.Utf8Charset;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.abt.component.AbtRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import d2.j;
import fg.a;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.List;
import mp.t;
import re.r;
import w2.h;
import zg.f;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements d.a, j.a, d2.e, ba.j, f.a, a.InterfaceC0183a, a.InterfaceC0075a, ba.g, fq.a, fq.c, Continuation, SuccessContinuation, re.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f144a;

    public /* synthetic */ d(int i10) {
        this.f144a = i10;
    }

    @Override // d2.e
    public void accept(Object obj) {
        ((b.a) obj).b();
    }

    @Override // ba.g
    public Object apply(Object obj) {
        switch (this.f144a) {
            case 16:
                ef.a.f12889b.getClass();
                return bf.a.f6728a.a((f0) obj).getBytes(Charset.forName(Utf8Charset.NAME));
            case 17:
            default:
                return ((yg.i) obj).p();
            case 18:
                List list = (List) obj;
                if (list != null) {
                    return new nq.i(list);
                }
                throw new NullPointerException("source is null");
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:23:0x005e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0065 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0061 A[SYNTHETIC] */
    @Override // bf.a.InterfaceC0075a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object c(JsonReader jsonReader) {
        int i10;
        switch (this.f144a) {
            case 14:
                return bf.a.b(jsonReader);
            default:
                lf.d dVar = bf.a.f6728a;
                jsonReader.beginObject();
                byte b9 = 0;
                long j10 = 0;
                String str = null;
                String str2 = null;
                long j11 = 0;
                while (jsonReader.hasNext()) {
                    String nextName = jsonReader.nextName();
                    nextName.getClass();
                    nextName.hashCode();
                    char c10 = 65535;
                    switch (nextName.hashCode()) {
                        case 3373707:
                            if (nextName.equals("name")) {
                                c10 = 0;
                            }
                            switch (c10) {
                                case 0:
                                    str = jsonReader.nextString();
                                    if (str == null) {
                                        throw new NullPointerException("Null name");
                                    }
                                case 1:
                                    j10 = jsonReader.nextLong();
                                    i10 = b9 | 2;
                                    b9 = (byte) i10;
                                case 2:
                                    str2 = new String(Base64.decode(jsonReader.nextString(), 2), f0.f683a);
                                case 3:
                                    i10 = b9 | 1;
                                    j11 = jsonReader.nextLong();
                                    b9 = (byte) i10;
                                default:
                                    jsonReader.skipValue();
                            }
                        case 3530753:
                            if (nextName.equals("size")) {
                                c10 = 1;
                            }
                            switch (c10) {
                            }
                        case 3601339:
                            if (nextName.equals("uuid")) {
                                c10 = 2;
                            }
                            switch (c10) {
                            }
                        case 1153765347:
                            if (nextName.equals("baseAddress")) {
                                c10 = 3;
                            }
                            switch (c10) {
                            }
                        default:
                            switch (c10) {
                            }
                    }
                }
                jsonReader.endObject();
                if (b9 == 3 && str != null) {
                    return new af.o(j11, j10, str, str2);
                }
                StringBuilder sb2 = new StringBuilder();
                if ((b9 & 1) == 0) {
                    sb2.append(" baseAddress");
                }
                if ((b9 & 2) == 0) {
                    sb2.append(" size");
                }
                if (str == null) {
                    sb2.append(" name");
                }
                throw new IllegalStateException(a0.f.j("Missing required properties:", sb2));
        }
    }

    @Override // zg.f.a
    public String d(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        if (applicationInfo != null) {
            return String.valueOf(applicationInfo.minSdkVersion);
        }
        return "";
    }

    @Override // androidx.media3.common.d.a
    public androidx.media3.common.d e(Bundle bundle) {
        List c0001a;
        boolean z10 = true;
        switch (this.f144a) {
            case 1:
                return new k.e(bundle.getLong(k.e.f4063i, -9223372036854775807L), bundle.getLong(k.e.f4064p, -9223372036854775807L), bundle.getLong(k.e.f4065q, -9223372036854775807L), bundle.getFloat(k.e.f4066r, -3.4028235E38f), bundle.getFloat(k.e.f4067s, -3.4028235E38f));
            case 2:
            default:
                int i10 = bundle.getInt(h.d.f33797d, -1);
                int[] intArray = bundle.getIntArray(h.d.f33798e);
                int i11 = bundle.getInt(h.d.f33799f, -1);
                if (i10 < 0 || i11 < 0) {
                    z10 = false;
                }
                ac.g.c(z10);
                intArray.getClass();
                return new h.d(i10, i11, intArray);
            case 3:
                String str = s.f4202e;
                if (bundle.getInt(q.f4195a, -1) != 3) {
                    z10 = false;
                }
                ac.g.c(z10);
                if (bundle.getBoolean(s.f4202e, false)) {
                    return new s(bundle.getBoolean(s.f4203f, false));
                }
                return new s();
            case 4:
                Bundle bundle2 = bundle.getBundle(v.f4257c);
                bundle2.getClass();
                u uVar = (u) u.f4239p.e(bundle2);
                int[] intArray2 = bundle.getIntArray(v.f4258d);
                intArray2.getClass();
                if (intArray2.length == 0) {
                    c0001a = Collections.emptyList();
                } else {
                    c0001a = new a.C0001a(0, intArray2.length, intArray2);
                }
                return new v(uVar, c0001a);
            case 5:
                c2.a aVar = c2.a.f7026z;
                a.C0081a c0081a = new a.C0081a();
                CharSequence charSequence = bundle.getCharSequence(c2.a.A);
                if (charSequence != null) {
                    c0081a.f7043a = charSequence;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(c2.a.B);
                if (alignment != null) {
                    c0081a.f7045c = alignment;
                }
                Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(c2.a.C);
                if (alignment2 != null) {
                    c0081a.f7046d = alignment2;
                }
                Bitmap bitmap = (Bitmap) bundle.getParcelable(c2.a.D);
                if (bitmap != null) {
                    c0081a.f7044b = bitmap;
                }
                String str2 = c2.a.E;
                if (bundle.containsKey(str2)) {
                    String str3 = c2.a.F;
                    if (bundle.containsKey(str3)) {
                        float f10 = bundle.getFloat(str2);
                        int i12 = bundle.getInt(str3);
                        c0081a.f7047e = f10;
                        c0081a.f7048f = i12;
                    }
                }
                String str4 = c2.a.G;
                if (bundle.containsKey(str4)) {
                    c0081a.f7049g = bundle.getInt(str4);
                }
                String str5 = c2.a.H;
                if (bundle.containsKey(str5)) {
                    c0081a.h = bundle.getFloat(str5);
                }
                String str6 = c2.a.I;
                if (bundle.containsKey(str6)) {
                    c0081a.f7050i = bundle.getInt(str6);
                }
                String str7 = c2.a.K;
                if (bundle.containsKey(str7)) {
                    String str8 = c2.a.J;
                    if (bundle.containsKey(str8)) {
                        float f11 = bundle.getFloat(str7);
                        int i13 = bundle.getInt(str8);
                        c0081a.f7052k = f11;
                        c0081a.f7051j = i13;
                    }
                }
                String str9 = c2.a.L;
                if (bundle.containsKey(str9)) {
                    c0081a.f7053l = bundle.getFloat(str9);
                }
                String str10 = c2.a.M;
                if (bundle.containsKey(str10)) {
                    c0081a.f7054m = bundle.getFloat(str10);
                }
                String str11 = c2.a.N;
                if (bundle.containsKey(str11)) {
                    c0081a.f7056o = bundle.getInt(str11);
                    c0081a.f7055n = true;
                }
                if (!bundle.getBoolean(c2.a.O, false)) {
                    c0081a.f7055n = false;
                }
                String str12 = c2.a.P;
                if (bundle.containsKey(str12)) {
                    c0081a.f7057p = bundle.getInt(str12);
                }
                String str13 = c2.a.Q;
                if (bundle.containsKey(str13)) {
                    c0081a.f7058q = bundle.getFloat(str13);
                }
                return c0081a.a();
        }
    }

    @Override // re.d
    public Object g(r rVar) {
        switch (this.f144a) {
            case 0:
                return AbtRegistrar.a(rVar);
            case 1:
                return ExecutorsRegistrar.f9878b.get();
            case 2:
                return TransportRegistrar.a(rVar);
            case 3:
                return FirebaseInstallationsRegistrar.a(rVar);
            default:
                return FirebaseSessionsRegistrar.b(rVar);
        }
    }

    @Override // d2.j.a
    public void invoke(Object obj) {
        ((p.c) obj).B();
    }

    @Override // fq.a
    public void run() {
        switch (this.f144a) {
            case 17:
                t.z("Impression store write success");
                return;
            default:
                t.z("Wrote to cache");
                return;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        Object obj = com.google.firebase.messaging.k.f10029c;
        return -1;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        return Tasks.forResult(null);
    }

    @Override // ba.j
    public void a(Exception exc) {
    }

    @Override // fg.a.InterfaceC0183a
    public void f(fg.b bVar) {
    }
}
