package w2;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.accessibility.CaptioningManager;
import androidx.media3.common.u;
import androidx.media3.common.v;
import androidx.media3.common.w;
import com.facebook.stetho.websocket.CloseCodes;
import com.google.android.gms.common.api.a;
import d2.y;
import h2.i0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.RandomAccess;
import t2.s;
import w2.a;
import w2.i;
import w2.k;
import w2.n;
import xd.l0;
import xd.m0;
import xd.n;
import xd.n0;
import xd.q0;
import xd.t;

/* compiled from: DefaultTrackSelector.java */
/* loaded from: classes.dex */
public final class h extends k {

    /* renamed from: j, reason: collision with root package name */
    public static final m0<Integer> f33757j;

    /* renamed from: k, reason: collision with root package name */
    public static final m0<Integer> f33758k;

    /* renamed from: c, reason: collision with root package name */
    public final Object f33759c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f33760d;

    /* renamed from: e, reason: collision with root package name */
    public final i.b f33761e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f33762f;

    /* renamed from: g, reason: collision with root package name */
    public c f33763g;
    public final e h;

    /* renamed from: i, reason: collision with root package name */
    public androidx.media3.common.b f33764i;

    /* compiled from: DefaultTrackSelector.java */
    /* loaded from: classes.dex */
    public static final class a extends g<a> implements Comparable<a> {
        public final int A;
        public final int B;
        public final boolean C;
        public final boolean D;

        /* renamed from: e, reason: collision with root package name */
        public final int f33765e;

        /* renamed from: f, reason: collision with root package name */
        public final boolean f33766f;

        /* renamed from: i, reason: collision with root package name */
        public final String f33767i;

        /* renamed from: p, reason: collision with root package name */
        public final c f33768p;

        /* renamed from: q, reason: collision with root package name */
        public final boolean f33769q;

        /* renamed from: r, reason: collision with root package name */
        public final int f33770r;

        /* renamed from: s, reason: collision with root package name */
        public final int f33771s;

        /* renamed from: t, reason: collision with root package name */
        public final int f33772t;
        public final boolean u;

        /* renamed from: v, reason: collision with root package name */
        public final int f33773v;

        /* renamed from: w, reason: collision with root package name */
        public final int f33774w;

        /* renamed from: x, reason: collision with root package name */
        public final boolean f33775x;

        /* renamed from: y, reason: collision with root package name */
        public final int f33776y;

        /* renamed from: z, reason: collision with root package name */
        public final int f33777z;

        public a(int i10, u uVar, int i11, c cVar, int i12, boolean z10, w2.g gVar) {
            super(i10, i11, uVar);
            int i13;
            int i14;
            int bitCount;
            boolean z11;
            boolean z12;
            boolean z13;
            String locale;
            String[] strArr;
            int i15;
            boolean z14;
            boolean z15;
            boolean z16;
            this.f33768p = cVar;
            this.f33767i = h.k(this.f33820d.f3964c);
            int i16 = 0;
            this.f33769q = h.i(i12, false);
            int i17 = 0;
            while (true) {
                int size = cVar.f4281v.size();
                i13 = a.e.API_PRIORITY_OTHER;
                if (i17 < size) {
                    i14 = h.h(this.f33820d, cVar.f4281v.get(i17), false);
                    if (i14 > 0) {
                        break;
                    } else {
                        i17++;
                    }
                } else {
                    i14 = 0;
                    i17 = Integer.MAX_VALUE;
                    break;
                }
            }
            this.f33771s = i17;
            this.f33770r = i14;
            int i18 = this.f33820d.f3966e;
            int i19 = cVar.f4282w;
            if (i18 != 0 && i18 == i19) {
                bitCount = Integer.MAX_VALUE;
            } else {
                bitCount = Integer.bitCount(i18 & i19);
            }
            this.f33772t = bitCount;
            androidx.media3.common.i iVar = this.f33820d;
            int i20 = iVar.f3966e;
            if (i20 != 0 && (i20 & 1) == 0) {
                z11 = false;
            } else {
                z11 = true;
            }
            this.u = z11;
            if ((iVar.f3965d & 1) != 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            this.f33775x = z12;
            int i21 = iVar.G;
            this.f33776y = i21;
            this.f33777z = iVar.H;
            int i22 = iVar.f3969p;
            this.A = i22;
            if ((i22 == -1 || i22 <= cVar.f4284y) && ((i21 == -1 || i21 <= cVar.f4283x) && gVar.apply(iVar))) {
                z13 = true;
            } else {
                z13 = false;
            }
            this.f33766f = z13;
            Configuration configuration = Resources.getSystem().getConfiguration();
            int i23 = y.f11361a;
            if (i23 >= 24) {
                strArr = configuration.getLocales().toLanguageTags().split(",", -1);
            } else {
                String[] strArr2 = new String[1];
                Locale locale2 = configuration.locale;
                if (i23 >= 21) {
                    locale = locale2.toLanguageTag();
                } else {
                    locale = locale2.toString();
                }
                strArr2[0] = locale;
                strArr = strArr2;
            }
            for (int i24 = 0; i24 < strArr.length; i24++) {
                strArr[i24] = y.L(strArr[i24]);
            }
            int i25 = 0;
            while (true) {
                if (i25 < strArr.length) {
                    i15 = h.h(this.f33820d, strArr[i25], false);
                    if (i15 > 0) {
                        break;
                    } else {
                        i25++;
                    }
                } else {
                    i15 = 0;
                    i25 = Integer.MAX_VALUE;
                    break;
                }
            }
            this.f33773v = i25;
            this.f33774w = i15;
            int i26 = 0;
            while (true) {
                t<String> tVar = cVar.f4285z;
                if (i26 >= tVar.size()) {
                    break;
                }
                String str = this.f33820d.f3973t;
                if (str != null && str.equals(tVar.get(i26))) {
                    i13 = i26;
                    break;
                }
                i26++;
            }
            this.B = i13;
            if ((i12 & 384) == 128) {
                z14 = true;
            } else {
                z14 = false;
            }
            this.C = z14;
            if ((i12 & 64) == 64) {
                z15 = true;
            } else {
                z15 = false;
            }
            this.D = z15;
            c cVar2 = this.f33768p;
            if (h.i(i12, cVar2.f33792t0) && ((z16 = this.f33766f) || cVar2.f33786n0)) {
                i16 = (!h.i(i12, false) || !z16 || this.f33820d.f3969p == -1 || cVar2.F || cVar2.E || (!cVar2.f33794v0 && z10)) ? 1 : 2;
            }
            this.f33765e = i16;
        }

        @Override // w2.h.g
        public final int d() {
            return this.f33765e;
        }

        @Override // w2.h.g
        public final boolean e(a aVar) {
            int i10;
            String str;
            int i11;
            a aVar2 = aVar;
            c cVar = this.f33768p;
            boolean z10 = cVar.f33789q0;
            androidx.media3.common.i iVar = aVar2.f33820d;
            androidx.media3.common.i iVar2 = this.f33820d;
            if ((z10 || ((i11 = iVar2.G) != -1 && i11 == iVar.G)) && ((cVar.f33787o0 || ((str = iVar2.f3973t) != null && TextUtils.equals(str, iVar.f3973t))) && (cVar.f33788p0 || ((i10 = iVar2.H) != -1 && i10 == iVar.H)))) {
                if (!cVar.f33790r0) {
                    if (this.C != aVar2.C || this.D != aVar2.D) {
                    }
                }
                return true;
            }
            return false;
        }

        @Override // java.lang.Comparable
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public final int compareTo(a aVar) {
            Object a10;
            m0<Integer> m0Var;
            boolean z10 = this.f33769q;
            boolean z11 = this.f33766f;
            if (z11 && z10) {
                a10 = h.f33757j;
            } else {
                a10 = h.f33757j.a();
            }
            xd.n c10 = xd.n.f35464a.c(z10, aVar.f33769q);
            Integer valueOf = Integer.valueOf(this.f33771s);
            Integer valueOf2 = Integer.valueOf(aVar.f33771s);
            l0.f35462a.getClass();
            q0 q0Var = q0.f35493a;
            xd.n b9 = c10.b(valueOf, valueOf2, q0Var).a(this.f33770r, aVar.f33770r).a(this.f33772t, aVar.f33772t).c(this.f33775x, aVar.f33775x).c(this.u, aVar.u).b(Integer.valueOf(this.f33773v), Integer.valueOf(aVar.f33773v), q0Var).a(this.f33774w, aVar.f33774w).c(z11, aVar.f33766f).b(Integer.valueOf(this.B), Integer.valueOf(aVar.B), q0Var);
            int i10 = this.A;
            Integer valueOf3 = Integer.valueOf(i10);
            int i11 = aVar.A;
            Integer valueOf4 = Integer.valueOf(i11);
            if (this.f33768p.E) {
                m0Var = h.f33757j.a();
            } else {
                m0Var = h.f33758k;
            }
            xd.n b10 = b9.b(valueOf3, valueOf4, m0Var).c(this.C, aVar.C).c(this.D, aVar.D).b(Integer.valueOf(this.f33776y), Integer.valueOf(aVar.f33776y), a10).b(Integer.valueOf(this.f33777z), Integer.valueOf(aVar.f33777z), a10);
            Integer valueOf5 = Integer.valueOf(i10);
            Integer valueOf6 = Integer.valueOf(i11);
            if (!y.a(this.f33767i, aVar.f33767i)) {
                a10 = h.f33758k;
            }
            return b10.b(valueOf5, valueOf6, a10).e();
        }
    }

    /* compiled from: DefaultTrackSelector.java */
    /* loaded from: classes.dex */
    public static final class b implements Comparable<b> {

        /* renamed from: a, reason: collision with root package name */
        public final boolean f33778a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f33779b;

        public b(androidx.media3.common.i iVar, int i10) {
            this.f33778a = (iVar.f3965d & 1) != 0;
            this.f33779b = h.i(i10, false);
        }

        @Override // java.lang.Comparable
        public final int compareTo(b bVar) {
            b bVar2 = bVar;
            return xd.n.f35464a.c(this.f33779b, bVar2.f33779b).c(this.f33778a, bVar2.f33778a).e();
        }
    }

    /* compiled from: DefaultTrackSelector.java */
    /* loaded from: classes.dex */
    public static final class d implements androidx.media3.common.d {

        /* renamed from: d, reason: collision with root package name */
        public static final String f33797d = y.G(0);

        /* renamed from: e, reason: collision with root package name */
        public static final String f33798e = y.G(1);

        /* renamed from: f, reason: collision with root package name */
        public static final String f33799f = y.G(2);

        /* renamed from: i, reason: collision with root package name */
        public static final a2.d f33800i = new a2.d(10);

        /* renamed from: a, reason: collision with root package name */
        public final int f33801a;

        /* renamed from: b, reason: collision with root package name */
        public final int[] f33802b;

        /* renamed from: c, reason: collision with root package name */
        public final int f33803c;

        public d(int i10, int i11, int[] iArr) {
            this.f33801a = i10;
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            this.f33802b = copyOf;
            this.f33803c = i11;
            Arrays.sort(copyOf);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f33801a == dVar.f33801a && Arrays.equals(this.f33802b, dVar.f33802b) && this.f33803c == dVar.f33803c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return ((Arrays.hashCode(this.f33802b) + (this.f33801a * 31)) * 31) + this.f33803c;
        }
    }

    /* compiled from: DefaultTrackSelector.java */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a, reason: collision with root package name */
        public final Spatializer f33804a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f33805b;

        /* renamed from: c, reason: collision with root package name */
        public Handler f33806c;

        /* renamed from: d, reason: collision with root package name */
        public a f33807d;

        /* compiled from: DefaultTrackSelector.java */
        /* loaded from: classes.dex */
        public class a implements Spatializer.OnSpatializerStateChangedListener {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ h f33808a;

            public a(h hVar) {
                this.f33808a = hVar;
            }

            @Override // android.media.Spatializer.OnSpatializerStateChangedListener
            public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z10) {
                h hVar = this.f33808a;
                m0<Integer> m0Var = h.f33757j;
                hVar.j();
            }

            @Override // android.media.Spatializer.OnSpatializerStateChangedListener
            public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z10) {
                h hVar = this.f33808a;
                m0<Integer> m0Var = h.f33757j;
                hVar.j();
            }
        }

        public e(Spatializer spatializer) {
            boolean z10;
            this.f33804a = spatializer;
            if (spatializer.getImmersiveAudioLevel() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f33805b = z10;
        }

        public static e f(Context context) {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager == null) {
                return null;
            }
            return new e(audioManager.getSpatializer());
        }

        public final boolean a(androidx.media3.common.b bVar, androidx.media3.common.i iVar) {
            boolean equals = "audio/eac3-joc".equals(iVar.f3973t);
            int i10 = iVar.G;
            if (equals && i10 == 16) {
                i10 = 12;
            }
            AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(y.n(i10));
            int i11 = iVar.H;
            if (i11 != -1) {
                channelMask.setSampleRate(i11);
            }
            return this.f33804a.canBeSpatialized(bVar.a().f3913a, channelMask.build());
        }

        public final void b(h hVar, Looper looper) {
            if (this.f33807d == null && this.f33806c == null) {
                this.f33807d = new a(hVar);
                Handler handler = new Handler(looper);
                this.f33806c = handler;
                this.f33804a.addOnSpatializerStateChangedListener(new j2.j(handler), this.f33807d);
            }
        }

        public final boolean c() {
            return this.f33804a.isAvailable();
        }

        public final boolean d() {
            return this.f33804a.isEnabled();
        }

        public final void e() {
            a aVar = this.f33807d;
            if (aVar != null && this.f33806c != null) {
                this.f33804a.removeOnSpatializerStateChangedListener(aVar);
                Handler handler = this.f33806c;
                int i10 = y.f11361a;
                handler.removeCallbacksAndMessages(null);
                this.f33806c = null;
                this.f33807d = null;
            }
        }
    }

    /* compiled from: DefaultTrackSelector.java */
    /* loaded from: classes.dex */
    public static final class f extends g<f> implements Comparable<f> {

        /* renamed from: e, reason: collision with root package name */
        public final int f33809e;

        /* renamed from: f, reason: collision with root package name */
        public final boolean f33810f;

        /* renamed from: i, reason: collision with root package name */
        public final boolean f33811i;

        /* renamed from: p, reason: collision with root package name */
        public final boolean f33812p;

        /* renamed from: q, reason: collision with root package name */
        public final int f33813q;

        /* renamed from: r, reason: collision with root package name */
        public final int f33814r;

        /* renamed from: s, reason: collision with root package name */
        public final int f33815s;

        /* renamed from: t, reason: collision with root package name */
        public final int f33816t;
        public final boolean u;

        public f(int i10, u uVar, int i11, c cVar, int i12, String str) {
            super(i10, i11, uVar);
            boolean z10;
            boolean z11;
            t<String> tVar;
            int i13;
            int i14;
            boolean z12;
            boolean z13;
            boolean z14;
            int i15 = 0;
            this.f33810f = h.i(i12, false);
            int i16 = this.f33820d.f3965d & (~cVar.C);
            if ((i16 & 1) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f33811i = z10;
            if ((i16 & 2) != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            this.f33812p = z11;
            t<String> tVar2 = cVar.A;
            if (tVar2.isEmpty()) {
                tVar = t.w("");
            } else {
                tVar = tVar2;
            }
            int i17 = 0;
            while (true) {
                int size = tVar.size();
                i13 = a.e.API_PRIORITY_OTHER;
                if (i17 < size) {
                    i14 = h.h(this.f33820d, tVar.get(i17), cVar.D);
                    if (i14 > 0) {
                        break;
                    } else {
                        i17++;
                    }
                } else {
                    i14 = 0;
                    i17 = Integer.MAX_VALUE;
                    break;
                }
            }
            this.f33813q = i17;
            this.f33814r = i14;
            int i18 = this.f33820d.f3966e;
            int i19 = cVar.B;
            i13 = (i18 == 0 || i18 != i19) ? Integer.bitCount(i18 & i19) : i13;
            this.f33815s = i13;
            if ((this.f33820d.f3966e & 1088) != 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            this.u = z12;
            if (h.k(str) == null) {
                z13 = true;
            } else {
                z13 = false;
            }
            int h = h.h(this.f33820d, str, z13);
            this.f33816t = h;
            if (i14 <= 0 && ((!tVar2.isEmpty() || i13 <= 0) && !this.f33811i && (!this.f33812p || h <= 0))) {
                z14 = false;
            } else {
                z14 = true;
            }
            if (h.i(i12, cVar.f33792t0) && z14) {
                i15 = 1;
            }
            this.f33809e = i15;
        }

        @Override // w2.h.g
        public final int d() {
            return this.f33809e;
        }

        @Override // w2.h.g
        public final /* bridge */ /* synthetic */ boolean e(f fVar) {
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0, types: [xd.q0, java.util.Comparator] */
        @Override // java.lang.Comparable
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public final int compareTo(f fVar) {
            xd.n c10 = xd.n.f35464a.c(this.f33810f, fVar.f33810f);
            Integer valueOf = Integer.valueOf(this.f33813q);
            Integer valueOf2 = Integer.valueOf(fVar.f33813q);
            l0 l0Var = l0.f35462a;
            l0Var.getClass();
            ?? r42 = q0.f35493a;
            xd.n b9 = c10.b(valueOf, valueOf2, r42);
            int i10 = this.f33814r;
            xd.n a10 = b9.a(i10, fVar.f33814r);
            int i11 = this.f33815s;
            xd.n c11 = a10.a(i11, fVar.f33815s).c(this.f33811i, fVar.f33811i);
            Boolean valueOf3 = Boolean.valueOf(this.f33812p);
            Boolean valueOf4 = Boolean.valueOf(fVar.f33812p);
            if (i10 != 0) {
                l0Var = r42;
            }
            xd.n a11 = c11.b(valueOf3, valueOf4, l0Var).a(this.f33816t, fVar.f33816t);
            if (i11 == 0) {
                a11 = a11.d(this.u, fVar.u);
            }
            return a11.e();
        }
    }

    /* compiled from: DefaultTrackSelector.java */
    /* loaded from: classes.dex */
    public static abstract class g<T extends g<T>> {

        /* renamed from: a, reason: collision with root package name */
        public final int f33817a;

        /* renamed from: b, reason: collision with root package name */
        public final u f33818b;

        /* renamed from: c, reason: collision with root package name */
        public final int f33819c;

        /* renamed from: d, reason: collision with root package name */
        public final androidx.media3.common.i f33820d;

        /* compiled from: DefaultTrackSelector.java */
        /* loaded from: classes.dex */
        public interface a<T extends g<T>> {
            n0 a(int i10, u uVar, int[] iArr);
        }

        public g(int i10, int i11, u uVar) {
            this.f33817a = i10;
            this.f33818b = uVar;
            this.f33819c = i11;
            this.f33820d = uVar.f4243d[i11];
        }

        public abstract int d();

        public abstract boolean e(T t7);
    }

    /* compiled from: DefaultTrackSelector.java */
    /* renamed from: w2.h$h, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0491h extends g<C0491h> {

        /* renamed from: e, reason: collision with root package name */
        public final boolean f33821e;

        /* renamed from: f, reason: collision with root package name */
        public final c f33822f;

        /* renamed from: i, reason: collision with root package name */
        public final boolean f33823i;

        /* renamed from: p, reason: collision with root package name */
        public final boolean f33824p;

        /* renamed from: q, reason: collision with root package name */
        public final int f33825q;

        /* renamed from: r, reason: collision with root package name */
        public final int f33826r;

        /* renamed from: s, reason: collision with root package name */
        public final int f33827s;

        /* renamed from: t, reason: collision with root package name */
        public final int f33828t;
        public final boolean u;

        /* renamed from: v, reason: collision with root package name */
        public final boolean f33829v;

        /* renamed from: w, reason: collision with root package name */
        public final int f33830w;

        /* renamed from: x, reason: collision with root package name */
        public final boolean f33831x;

        /* renamed from: y, reason: collision with root package name */
        public final boolean f33832y;

        /* renamed from: z, reason: collision with root package name */
        public final int f33833z;

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:128:0x00ec  */
        /* JADX WARN: Removed duplicated region for block: B:129:0x00e1  */
        /* JADX WARN: Removed duplicated region for block: B:133:0x00d7 A[EDGE_INSN: B:133:0x00d7->B:70:0x00d7 BREAK  A[LOOP:0: B:62:0x00ba->B:131:0x00d4], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:49:0x008c  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x009f A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:58:0x00b0  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x00c2  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x00df  */
        /* JADX WARN: Removed duplicated region for block: B:75:0x00ea  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x00f7  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x014d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C0491h(int i10, u uVar, int i11, c cVar, int i12, int i13, boolean z10) {
            super(i10, i11, uVar);
            int i14;
            boolean z11;
            boolean z12;
            boolean z13;
            int i15;
            int i16;
            int i17;
            int i18;
            int bitCount;
            int i19;
            boolean z14;
            int i20;
            t<String> tVar;
            boolean z15;
            boolean z16;
            androidx.media3.common.i iVar;
            String str;
            int i21;
            boolean z17;
            boolean z18;
            int i22;
            androidx.media3.common.i iVar2;
            int i23;
            int i24;
            float f10;
            int i25;
            androidx.media3.common.i iVar3;
            int i26;
            int i27;
            int i28;
            this.f33822f = cVar;
            if (cVar.f33784l0) {
                i14 = 24;
            } else {
                i14 = 16;
            }
            int i29 = 0;
            if (cVar.f33783k0 && (i13 & i14) != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            this.f33829v = z11;
            if (z10 && (((i26 = (iVar3 = this.f33820d).f3977y) == -1 || i26 <= cVar.f4269a) && ((i27 = iVar3.f3978z) == -1 || i27 <= cVar.f4270b))) {
                float f11 = iVar3.A;
                if ((f11 == -1.0f || f11 <= cVar.f4271c) && ((i28 = iVar3.f3969p) == -1 || i28 <= cVar.f4272d)) {
                    z12 = true;
                    this.f33821e = z12;
                    if (z10 && (((i23 = (iVar2 = this.f33820d).f3977y) == -1 || i23 >= cVar.f4273e) && ((i24 = iVar2.f3978z) == -1 || i24 >= cVar.f4274f))) {
                        f10 = iVar2.A;
                        if ((f10 != -1.0f || f10 >= cVar.f4275i) && ((i25 = iVar2.f3969p) == -1 || i25 >= cVar.f4276p)) {
                            z13 = true;
                            this.f33823i = z13;
                            this.f33824p = h.i(i12, false);
                            androidx.media3.common.i iVar4 = this.f33820d;
                            this.f33825q = iVar4.f3969p;
                            i15 = iVar4.f3977y;
                            if (i15 == -1 && (i22 = iVar4.f3978z) != -1) {
                                i16 = i15 * i22;
                            } else {
                                i16 = -1;
                            }
                            this.f33826r = i16;
                            i17 = iVar4.f3966e;
                            int i30 = a.e.API_PRIORITY_OTHER;
                            i18 = cVar.u;
                            if (i17 == 0 && i17 == i18) {
                                bitCount = Integer.MAX_VALUE;
                            } else {
                                bitCount = Integer.bitCount(i17 & i18);
                            }
                            this.f33828t = bitCount;
                            i19 = this.f33820d.f3966e;
                            if (i19 == 0 && (i19 & 1) == 0) {
                                z14 = false;
                            } else {
                                z14 = true;
                            }
                            this.u = z14;
                            i20 = 0;
                            while (true) {
                                tVar = cVar.f4280t;
                                if (i20 < tVar.size()) {
                                    String str2 = this.f33820d.f3973t;
                                    if (str2 != null && str2.equals(tVar.get(i20))) {
                                        i30 = i20;
                                        break;
                                    }
                                    i20++;
                                } else {
                                    break;
                                }
                            }
                            this.f33827s = i30;
                            if ((i12 & 384) != 128) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            this.f33831x = z15;
                            if ((i12 & 64) != 64) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            this.f33832y = z16;
                            iVar = this.f33820d;
                            str = iVar.f3973t;
                            if (str != null) {
                                i21 = 3;
                                switch (str.hashCode()) {
                                    case -1851077871:
                                        if (str.equals("video/dolby-vision")) {
                                            z18 = false;
                                            break;
                                        }
                                        z18 = -1;
                                        break;
                                    case -1662735862:
                                        if (str.equals("video/av01")) {
                                            z18 = true;
                                            break;
                                        }
                                        z18 = -1;
                                        break;
                                    case -1662541442:
                                        if (str.equals("video/hevc")) {
                                            z18 = 2;
                                            break;
                                        }
                                        z18 = -1;
                                        break;
                                    case 1331836730:
                                        if (str.equals("video/avc")) {
                                            z18 = 3;
                                            break;
                                        }
                                        z18 = -1;
                                        break;
                                    case 1599127257:
                                        if (str.equals("video/x-vnd.on2.vp9")) {
                                            z18 = 4;
                                            break;
                                        }
                                        z18 = -1;
                                        break;
                                    default:
                                        z18 = -1;
                                        break;
                                }
                                switch (z18) {
                                    case false:
                                        i21 = 5;
                                        break;
                                    case true:
                                        i21 = 4;
                                        break;
                                    case true:
                                        i21 = 1;
                                        break;
                                    case true:
                                        i21 = 2;
                                        break;
                                }
                                this.f33833z = i21;
                                if ((iVar.f3966e & 16384) == 0) {
                                    c cVar2 = this.f33822f;
                                    if (h.i(i12, cVar2.f33792t0) && ((z17 = this.f33821e) || cVar2.f33782j0)) {
                                        i29 = (!h.i(i12, false) || !this.f33823i || !z17 || iVar.f3969p == -1 || cVar2.F || cVar2.E || (i14 & i12) == 0) ? 1 : 2;
                                    }
                                }
                                this.f33830w = i29;
                            }
                            i21 = 0;
                            this.f33833z = i21;
                            if ((iVar.f3966e & 16384) == 0) {
                            }
                            this.f33830w = i29;
                        }
                    }
                    z13 = false;
                    this.f33823i = z13;
                    this.f33824p = h.i(i12, false);
                    androidx.media3.common.i iVar42 = this.f33820d;
                    this.f33825q = iVar42.f3969p;
                    i15 = iVar42.f3977y;
                    if (i15 == -1) {
                    }
                    i16 = -1;
                    this.f33826r = i16;
                    i17 = iVar42.f3966e;
                    int i302 = a.e.API_PRIORITY_OTHER;
                    i18 = cVar.u;
                    if (i17 == 0) {
                    }
                    bitCount = Integer.bitCount(i17 & i18);
                    this.f33828t = bitCount;
                    i19 = this.f33820d.f3966e;
                    if (i19 == 0) {
                    }
                    z14 = true;
                    this.u = z14;
                    i20 = 0;
                    while (true) {
                        tVar = cVar.f4280t;
                        if (i20 < tVar.size()) {
                        }
                        i20++;
                    }
                    this.f33827s = i302;
                    if ((i12 & 384) != 128) {
                    }
                    this.f33831x = z15;
                    if ((i12 & 64) != 64) {
                    }
                    this.f33832y = z16;
                    iVar = this.f33820d;
                    str = iVar.f3973t;
                    if (str != null) {
                    }
                    i21 = 0;
                    this.f33833z = i21;
                    if ((iVar.f3966e & 16384) == 0) {
                    }
                    this.f33830w = i29;
                }
            }
            z12 = false;
            this.f33821e = z12;
            if (z10) {
                f10 = iVar2.A;
                if (f10 != -1.0f) {
                }
                z13 = true;
                this.f33823i = z13;
                this.f33824p = h.i(i12, false);
                androidx.media3.common.i iVar422 = this.f33820d;
                this.f33825q = iVar422.f3969p;
                i15 = iVar422.f3977y;
                if (i15 == -1) {
                }
                i16 = -1;
                this.f33826r = i16;
                i17 = iVar422.f3966e;
                int i3022 = a.e.API_PRIORITY_OTHER;
                i18 = cVar.u;
                if (i17 == 0) {
                }
                bitCount = Integer.bitCount(i17 & i18);
                this.f33828t = bitCount;
                i19 = this.f33820d.f3966e;
                if (i19 == 0) {
                }
                z14 = true;
                this.u = z14;
                i20 = 0;
                while (true) {
                    tVar = cVar.f4280t;
                    if (i20 < tVar.size()) {
                    }
                    i20++;
                }
                this.f33827s = i3022;
                if ((i12 & 384) != 128) {
                }
                this.f33831x = z15;
                if ((i12 & 64) != 64) {
                }
                this.f33832y = z16;
                iVar = this.f33820d;
                str = iVar.f3973t;
                if (str != null) {
                }
                i21 = 0;
                this.f33833z = i21;
                if ((iVar.f3966e & 16384) == 0) {
                }
                this.f33830w = i29;
            }
            z13 = false;
            this.f33823i = z13;
            this.f33824p = h.i(i12, false);
            androidx.media3.common.i iVar4222 = this.f33820d;
            this.f33825q = iVar4222.f3969p;
            i15 = iVar4222.f3977y;
            if (i15 == -1) {
            }
            i16 = -1;
            this.f33826r = i16;
            i17 = iVar4222.f3966e;
            int i30222 = a.e.API_PRIORITY_OTHER;
            i18 = cVar.u;
            if (i17 == 0) {
            }
            bitCount = Integer.bitCount(i17 & i18);
            this.f33828t = bitCount;
            i19 = this.f33820d.f3966e;
            if (i19 == 0) {
            }
            z14 = true;
            this.u = z14;
            i20 = 0;
            while (true) {
                tVar = cVar.f4280t;
                if (i20 < tVar.size()) {
                }
                i20++;
            }
            this.f33827s = i30222;
            if ((i12 & 384) != 128) {
            }
            this.f33831x = z15;
            if ((i12 & 64) != 64) {
            }
            this.f33832y = z16;
            iVar = this.f33820d;
            str = iVar.f3973t;
            if (str != null) {
            }
            i21 = 0;
            this.f33833z = i21;
            if ((iVar.f3966e & 16384) == 0) {
            }
            this.f33830w = i29;
        }

        public static int h(C0491h c0491h, C0491h c0491h2) {
            Object a10;
            m0<Integer> m0Var;
            if (c0491h.f33821e && c0491h.f33824p) {
                a10 = h.f33757j;
            } else {
                a10 = h.f33757j.a();
            }
            n.a aVar = xd.n.f35464a;
            int i10 = c0491h.f33825q;
            Integer valueOf = Integer.valueOf(i10);
            Integer valueOf2 = Integer.valueOf(c0491h2.f33825q);
            if (c0491h.f33822f.E) {
                m0Var = h.f33757j.a();
            } else {
                m0Var = h.f33758k;
            }
            return aVar.b(valueOf, valueOf2, m0Var).b(Integer.valueOf(c0491h.f33826r), Integer.valueOf(c0491h2.f33826r), a10).b(Integer.valueOf(i10), Integer.valueOf(c0491h2.f33825q), a10).e();
        }

        public static int i(C0491h c0491h, C0491h c0491h2) {
            xd.n c10 = xd.n.f35464a.c(c0491h.f33824p, c0491h2.f33824p).a(c0491h.f33828t, c0491h2.f33828t).c(c0491h.u, c0491h2.u).c(c0491h.f33821e, c0491h2.f33821e).c(c0491h.f33823i, c0491h2.f33823i);
            Integer valueOf = Integer.valueOf(c0491h.f33827s);
            Integer valueOf2 = Integer.valueOf(c0491h2.f33827s);
            l0.f35462a.getClass();
            xd.n b9 = c10.b(valueOf, valueOf2, q0.f35493a);
            boolean z10 = c0491h2.f33831x;
            boolean z11 = c0491h.f33831x;
            xd.n c11 = b9.c(z11, z10);
            boolean z12 = c0491h2.f33832y;
            boolean z13 = c0491h.f33832y;
            xd.n c12 = c11.c(z13, z12);
            if (z11 && z13) {
                c12 = c12.a(c0491h.f33833z, c0491h2.f33833z);
            }
            return c12.e();
        }

        @Override // w2.h.g
        public final int d() {
            return this.f33830w;
        }

        @Override // w2.h.g
        public final boolean e(C0491h c0491h) {
            C0491h c0491h2 = c0491h;
            if (this.f33829v || y.a(this.f33820d.f3973t, c0491h2.f33820d.f3973t)) {
                if (!this.f33822f.f33785m0) {
                    if (this.f33831x != c0491h2.f33831x || this.f33832y != c0491h2.f33832y) {
                    }
                }
                return true;
            }
            return false;
        }
    }

    static {
        m0<Integer> mVar;
        m0<Integer> mVar2;
        Comparator dVar = new w2.d(0);
        if (dVar instanceof m0) {
            mVar = (m0) dVar;
        } else {
            mVar = new xd.m(dVar);
        }
        f33757j = mVar;
        Comparator eVar = new w2.e(0);
        if (eVar instanceof m0) {
            mVar2 = (m0) eVar;
        } else {
            mVar2 = new xd.m(eVar);
        }
        f33758k = mVar2;
    }

    public h(Context context) {
        Context context2;
        boolean z10;
        a.b bVar = new a.b();
        c cVar = c.f33780y0;
        c j10 = new c.a(context).j();
        this.f33759c = new Object();
        if (context != null) {
            context2 = context.getApplicationContext();
        } else {
            context2 = null;
        }
        this.f33760d = context2;
        this.f33761e = bVar;
        this.f33763g = j10;
        this.f33764i = androidx.media3.common.b.f3906i;
        if (context != null && y.J(context)) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f33762f = z10;
        if (!z10 && context != null && y.f11361a >= 32) {
            this.h = e.f(context);
        }
        if (this.f33763g.f33791s0 && context == null) {
            d2.k.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void g(s sVar, c cVar, HashMap hashMap) {
        for (int i10 = 0; i10 < sVar.f31465a; i10++) {
            v vVar = cVar.G.get(sVar.a(i10));
            if (vVar != null) {
                u uVar = vVar.f4260a;
                v vVar2 = (v) hashMap.get(Integer.valueOf(uVar.f4242c));
                if (vVar2 == null || (vVar2.f4261b.isEmpty() && !vVar.f4261b.isEmpty())) {
                    hashMap.put(Integer.valueOf(uVar.f4242c), vVar);
                }
            }
        }
    }

    public static int h(androidx.media3.common.i iVar, String str, boolean z10) {
        if (!TextUtils.isEmpty(str) && str.equals(iVar.f3964c)) {
            return 4;
        }
        String k10 = k(str);
        String k11 = k(iVar.f3964c);
        if (k11 != null && k10 != null) {
            if (!k11.startsWith(k10) && !k10.startsWith(k11)) {
                int i10 = y.f11361a;
                if (!k11.split("-", 2)[0].equals(k10.split("-", 2)[0])) {
                    return 0;
                }
                return 2;
            }
            return 3;
        }
        if (!z10 || k11 != null) {
            return 0;
        }
        return 1;
    }

    public static boolean i(int i10, boolean z10) {
        int i11 = i10 & 7;
        if (i11 != 4 && (!z10 || i11 != 3)) {
            return false;
        }
        return true;
    }

    public static String k(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    public static Pair l(int i10, k.a aVar, int[][][] iArr, g.a aVar2, Comparator comparator) {
        RandomAccess randomAccess;
        boolean z10;
        k.a aVar3 = aVar;
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < aVar3.f33837a) {
            if (i10 == aVar3.f33838b[i11]) {
                s sVar = aVar3.f33839c[i11];
                for (int i12 = 0; i12 < sVar.f31465a; i12++) {
                    u a10 = sVar.a(i12);
                    n0 a11 = aVar2.a(i11, a10, iArr[i11][i12]);
                    int i13 = a10.f4240a;
                    boolean[] zArr = new boolean[i13];
                    for (int i14 = 0; i14 < i13; i14++) {
                        g gVar = (g) a11.get(i14);
                        int d5 = gVar.d();
                        if (!zArr[i14] && d5 != 0) {
                            if (d5 == 1) {
                                randomAccess = t.w(gVar);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(gVar);
                                for (int i15 = i14 + 1; i15 < i13; i15++) {
                                    g gVar2 = (g) a11.get(i15);
                                    if (gVar2.d() == 2 && gVar.e(gVar2)) {
                                        arrayList2.add(gVar2);
                                        z10 = true;
                                        zArr[i15] = true;
                                    } else {
                                        z10 = true;
                                    }
                                }
                                randomAccess = arrayList2;
                            }
                            arrayList.add(randomAccess);
                        }
                    }
                }
            }
            i11++;
            aVar3 = aVar;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i16 = 0; i16 < list.size(); i16++) {
            iArr2[i16] = ((g) list.get(i16)).f33819c;
        }
        g gVar3 = (g) list.get(0);
        return Pair.create(new i.a(0, gVar3.f33818b, iArr2), Integer.valueOf(gVar3.f33817a));
    }

    @Override // w2.n
    public final w a() {
        c cVar;
        synchronized (this.f33759c) {
            cVar = this.f33763g;
        }
        return cVar;
    }

    @Override // w2.n
    public final void c() {
        e eVar;
        synchronized (this.f33759c) {
            if (y.f11361a >= 32 && (eVar = this.h) != null) {
                eVar.e();
            }
        }
        super.c();
    }

    @Override // w2.n
    public final void e(androidx.media3.common.b bVar) {
        boolean z10;
        synchronized (this.f33759c) {
            if (!this.f33764i.equals(bVar)) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f33764i = bVar;
        }
        if (z10) {
            j();
        }
    }

    @Override // w2.n
    public final void f(w wVar) {
        c cVar;
        if (wVar instanceof c) {
            m((c) wVar);
        }
        synchronized (this.f33759c) {
            cVar = this.f33763g;
        }
        c.a aVar = new c.a(cVar);
        aVar.c(wVar);
        m(new c(aVar));
    }

    public final void j() {
        boolean z10;
        n.a aVar;
        e eVar;
        synchronized (this.f33759c) {
            if (this.f33763g.f33791s0 && !this.f33762f && y.f11361a >= 32 && (eVar = this.h) != null && eVar.f33805b) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        if (z10 && (aVar = this.f33843a) != null) {
            ((i0) aVar).f15296p.g(10);
        }
    }

    public final void m(c cVar) {
        boolean z10;
        cVar.getClass();
        synchronized (this.f33759c) {
            if (!this.f33763g.equals(cVar)) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f33763g = cVar;
        }
        if (z10) {
            if (cVar.f33791s0 && this.f33760d == null) {
                d2.k.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            n.a aVar = this.f33843a;
            if (aVar != null) {
                ((i0) aVar).f15296p.g(10);
            }
        }
    }

    /* compiled from: DefaultTrackSelector.java */
    /* loaded from: classes.dex */
    public static final class c extends w {

        /* renamed from: j0, reason: collision with root package name */
        public final boolean f33782j0;

        /* renamed from: k0, reason: collision with root package name */
        public final boolean f33783k0;

        /* renamed from: l0, reason: collision with root package name */
        public final boolean f33784l0;

        /* renamed from: m0, reason: collision with root package name */
        public final boolean f33785m0;

        /* renamed from: n0, reason: collision with root package name */
        public final boolean f33786n0;

        /* renamed from: o0, reason: collision with root package name */
        public final boolean f33787o0;

        /* renamed from: p0, reason: collision with root package name */
        public final boolean f33788p0;

        /* renamed from: q0, reason: collision with root package name */
        public final boolean f33789q0;

        /* renamed from: r0, reason: collision with root package name */
        public final boolean f33790r0;

        /* renamed from: s0, reason: collision with root package name */
        public final boolean f33791s0;

        /* renamed from: t0, reason: collision with root package name */
        public final boolean f33792t0;

        /* renamed from: u0, reason: collision with root package name */
        public final boolean f33793u0;

        /* renamed from: v0, reason: collision with root package name */
        public final boolean f33794v0;

        /* renamed from: w0, reason: collision with root package name */
        public final SparseArray<Map<s, d>> f33795w0;

        /* renamed from: x0, reason: collision with root package name */
        public final SparseBooleanArray f33796x0;

        /* renamed from: y0, reason: collision with root package name */
        public static final c f33780y0 = new a().j();

        /* renamed from: z0, reason: collision with root package name */
        public static final String f33781z0 = y.G(CloseCodes.NORMAL_CLOSURE);
        public static final String A0 = y.G(1001);
        public static final String B0 = y.G(CloseCodes.PROTOCOL_ERROR);
        public static final String C0 = y.G(1003);
        public static final String D0 = y.G(1004);
        public static final String E0 = y.G(1005);
        public static final String F0 = y.G(CloseCodes.CLOSED_ABNORMALLY);
        public static final String G0 = y.G(1007);
        public static final String H0 = y.G(1008);
        public static final String I0 = y.G(1009);
        public static final String J0 = y.G(1010);
        public static final String K0 = y.G(CloseCodes.UNEXPECTED_CONDITION);
        public static final String L0 = y.G(1012);
        public static final String M0 = y.G(1013);
        public static final String N0 = y.G(1014);
        public static final String O0 = y.G(1015);
        public static final String P0 = y.G(1016);

        public c(a aVar) {
            super(aVar);
            this.f33782j0 = aVar.A;
            this.f33783k0 = aVar.B;
            this.f33784l0 = aVar.C;
            this.f33785m0 = aVar.D;
            this.f33786n0 = aVar.E;
            this.f33787o0 = aVar.F;
            this.f33788p0 = aVar.G;
            this.f33789q0 = aVar.H;
            this.f33790r0 = aVar.I;
            this.f33791s0 = aVar.J;
            this.f33792t0 = aVar.K;
            this.f33793u0 = aVar.L;
            this.f33794v0 = aVar.M;
            this.f33795w0 = aVar.N;
            this.f33796x0 = aVar.O;
        }

        @Override // androidx.media3.common.w
        public final w.a a() {
            return new a(this);
        }

        /* JADX WARN: Removed duplicated region for block: B:41:0x008b  */
        /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:65:0x00f3 A[LOOP:0: B:47:0x009c->B:65:0x00f3, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:66:0x0099 A[SYNTHETIC] */
        @Override // androidx.media3.common.w
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean equals(Object obj) {
            boolean z10;
            boolean z11;
            boolean z12;
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            if (super.equals(cVar) && this.f33782j0 == cVar.f33782j0 && this.f33783k0 == cVar.f33783k0 && this.f33784l0 == cVar.f33784l0 && this.f33785m0 == cVar.f33785m0 && this.f33786n0 == cVar.f33786n0 && this.f33787o0 == cVar.f33787o0 && this.f33788p0 == cVar.f33788p0 && this.f33789q0 == cVar.f33789q0 && this.f33790r0 == cVar.f33790r0 && this.f33791s0 == cVar.f33791s0 && this.f33792t0 == cVar.f33792t0 && this.f33793u0 == cVar.f33793u0 && this.f33794v0 == cVar.f33794v0) {
                SparseBooleanArray sparseBooleanArray = this.f33796x0;
                int size = sparseBooleanArray.size();
                SparseBooleanArray sparseBooleanArray2 = cVar.f33796x0;
                if (sparseBooleanArray2.size() == size) {
                    for (int i10 = 0; i10 < size; i10++) {
                        if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i10)) >= 0) {
                        }
                    }
                    z10 = true;
                    if (z10) {
                        SparseArray<Map<s, d>> sparseArray = this.f33795w0;
                        int size2 = sparseArray.size();
                        SparseArray<Map<s, d>> sparseArray2 = cVar.f33795w0;
                        if (sparseArray2.size() == size2) {
                            for (int i11 = 0; i11 < size2; i11++) {
                                int indexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i11));
                                if (indexOfKey >= 0) {
                                    Map<s, d> valueAt = sparseArray.valueAt(i11);
                                    Map<s, d> valueAt2 = sparseArray2.valueAt(indexOfKey);
                                    if (valueAt2.size() == valueAt.size()) {
                                        for (Map.Entry<s, d> entry : valueAt.entrySet()) {
                                            s key = entry.getKey();
                                            if (valueAt2.containsKey(key) && y.a(entry.getValue(), valueAt2.get(key))) {
                                            }
                                        }
                                        z12 = true;
                                        if (!z12) {
                                        }
                                    }
                                    z12 = false;
                                    if (!z12) {
                                    }
                                }
                            }
                            z11 = true;
                            if (z11) {
                                return true;
                            }
                        }
                        z11 = false;
                        if (z11) {
                        }
                    }
                }
                z10 = false;
                if (z10) {
                }
            }
            return false;
        }

        @Override // androidx.media3.common.w
        public final int hashCode() {
            return ((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.f33782j0 ? 1 : 0)) * 31) + (this.f33783k0 ? 1 : 0)) * 31) + (this.f33784l0 ? 1 : 0)) * 31) + (this.f33785m0 ? 1 : 0)) * 31) + (this.f33786n0 ? 1 : 0)) * 31) + (this.f33787o0 ? 1 : 0)) * 31) + (this.f33788p0 ? 1 : 0)) * 31) + (this.f33789q0 ? 1 : 0)) * 31) + (this.f33790r0 ? 1 : 0)) * 31) + (this.f33791s0 ? 1 : 0)) * 31) + (this.f33792t0 ? 1 : 0)) * 31) + (this.f33793u0 ? 1 : 0)) * 31) + (this.f33794v0 ? 1 : 0);
        }

        /* compiled from: DefaultTrackSelector.java */
        /* loaded from: classes.dex */
        public static final class a extends w.a {
            public boolean A;
            public boolean B;
            public boolean C;
            public boolean D;
            public boolean E;
            public boolean F;
            public boolean G;
            public boolean H;
            public boolean I;
            public boolean J;
            public boolean K;
            public boolean L;
            public boolean M;
            public final SparseArray<Map<s, d>> N;
            public final SparseBooleanArray O;

            public a(Context context) {
                m(context);
                super.i(context, true);
                this.N = new SparseArray<>();
                this.O = new SparseBooleanArray();
                k();
            }

            @Override // androidx.media3.common.w.a
            public final w a() {
                return new c(this);
            }

            @Override // androidx.media3.common.w.a
            public final w.a b(int i10) {
                super.b(i10);
                return this;
            }

            @Override // androidx.media3.common.w.a
            public final w.a e() {
                this.u = -3;
                return this;
            }

            @Override // androidx.media3.common.w.a
            public final w.a f(v vVar) {
                super.f(vVar);
                return this;
            }

            @Override // androidx.media3.common.w.a
            public final w.a g(int i10) {
                super.g(i10);
                return this;
            }

            @Override // androidx.media3.common.w.a
            public final w.a h(int i10, int i11, boolean z10) {
                super.h(i10, i11, z10);
                return this;
            }

            public final c j() {
                return new c(this);
            }

            public final void k() {
                this.A = true;
                this.B = false;
                this.C = true;
                this.D = false;
                this.E = true;
                this.F = false;
                this.G = false;
                this.H = false;
                this.I = false;
                this.J = true;
                this.K = true;
                this.L = false;
                this.M = true;
            }

            public final w.a l() {
                this.f4286a = 1279;
                this.f4287b = 719;
                return this;
            }

            public final void m(Context context) {
                CaptioningManager captioningManager;
                String locale;
                int i10 = y.f11361a;
                if (i10 >= 19) {
                    if ((i10 >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
                        this.f4304t = 1088;
                        Locale locale2 = captioningManager.getLocale();
                        if (locale2 != null) {
                            if (i10 >= 21) {
                                locale = locale2.toLanguageTag();
                            } else {
                                locale = locale2.toString();
                            }
                            this.f4303s = t.w(locale);
                        }
                    }
                }
            }

            public final void n(Context context) {
                super.i(context, false);
            }

            @Deprecated
            public a() {
                this.N = new SparseArray<>();
                this.O = new SparseBooleanArray();
                k();
            }

            public a(c cVar) {
                super(cVar);
                this.A = cVar.f33782j0;
                this.B = cVar.f33783k0;
                this.C = cVar.f33784l0;
                this.D = cVar.f33785m0;
                this.E = cVar.f33786n0;
                this.F = cVar.f33787o0;
                this.G = cVar.f33788p0;
                this.H = cVar.f33789q0;
                this.I = cVar.f33790r0;
                this.J = cVar.f33791s0;
                this.K = cVar.f33792t0;
                this.L = cVar.f33793u0;
                this.M = cVar.f33794v0;
                SparseArray<Map<s, d>> sparseArray = new SparseArray<>();
                int i10 = 0;
                while (true) {
                    SparseArray<Map<s, d>> sparseArray2 = cVar.f33795w0;
                    if (i10 < sparseArray2.size()) {
                        sparseArray.put(sparseArray2.keyAt(i10), new HashMap(sparseArray2.valueAt(i10)));
                        i10++;
                    } else {
                        this.N = sparseArray;
                        this.O = cVar.f33796x0.clone();
                        return;
                    }
                }
            }

            public a(Bundle bundle) {
                super(bundle);
                n0 a10;
                SparseArray sparseArray;
                SparseBooleanArray sparseBooleanArray;
                k();
                c cVar = c.f33780y0;
                this.A = bundle.getBoolean(c.f33781z0, cVar.f33782j0);
                this.B = bundle.getBoolean(c.A0, cVar.f33783k0);
                this.C = bundle.getBoolean(c.B0, cVar.f33784l0);
                this.D = bundle.getBoolean(c.N0, cVar.f33785m0);
                this.E = bundle.getBoolean(c.C0, cVar.f33786n0);
                this.F = bundle.getBoolean(c.D0, cVar.f33787o0);
                this.G = bundle.getBoolean(c.E0, cVar.f33788p0);
                this.H = bundle.getBoolean(c.F0, cVar.f33789q0);
                this.I = bundle.getBoolean(c.O0, cVar.f33790r0);
                this.J = bundle.getBoolean(c.P0, cVar.f33791s0);
                this.K = bundle.getBoolean(c.G0, cVar.f33792t0);
                this.L = bundle.getBoolean(c.H0, cVar.f33793u0);
                this.M = bundle.getBoolean(c.I0, cVar.f33794v0);
                this.N = new SparseArray<>();
                int[] intArray = bundle.getIntArray(c.J0);
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(c.K0);
                if (parcelableArrayList == null) {
                    a10 = n0.f35468e;
                } else {
                    a10 = d2.a.a(s.f31464f, parcelableArrayList);
                }
                SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(c.L0);
                if (sparseParcelableArray == null) {
                    sparseArray = new SparseArray();
                } else {
                    a2.d dVar = d.f33800i;
                    SparseArray sparseArray2 = new SparseArray(sparseParcelableArray.size());
                    for (int i10 = 0; i10 < sparseParcelableArray.size(); i10++) {
                        sparseArray2.put(sparseParcelableArray.keyAt(i10), dVar.e((Bundle) sparseParcelableArray.valueAt(i10)));
                    }
                    sparseArray = sparseArray2;
                }
                if (intArray != null && intArray.length == a10.f35470d) {
                    for (int i11 = 0; i11 < intArray.length; i11++) {
                        int i12 = intArray[i11];
                        s sVar = (s) a10.get(i11);
                        d dVar2 = (d) sparseArray.get(i11);
                        SparseArray<Map<s, d>> sparseArray3 = this.N;
                        Map<s, d> map = sparseArray3.get(i12);
                        if (map == null) {
                            map = new HashMap<>();
                            sparseArray3.put(i12, map);
                        }
                        if (!map.containsKey(sVar) || !y.a(map.get(sVar), dVar2)) {
                            map.put(sVar, dVar2);
                        }
                    }
                }
                int[] intArray2 = bundle.getIntArray(c.M0);
                if (intArray2 == null) {
                    sparseBooleanArray = new SparseBooleanArray();
                } else {
                    SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray(intArray2.length);
                    for (int i13 : intArray2) {
                        sparseBooleanArray2.append(i13, true);
                    }
                    sparseBooleanArray = sparseBooleanArray2;
                }
                this.O = sparseBooleanArray;
            }
        }
    }
}
