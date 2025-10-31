package wl;

import android.app.Application;
import android.os.Bundle;
import android.view.View;
import ar.a;
import com.fastretailing.data.collection.entity.RegistrationItem;
import com.fastretailing.data.iq.entity.Bubble;
import com.fastretailing.data.iq.entity.Icon;
import com.fastretailing.data.preferences.entity.IqChatSetting;
import com.fastretailing.data.product.entity.ProductFlags;
import com.fastretailing.data.product.entity.SalesPriceSummary;
import com.uniqlo.ja.catalogue.view.widget.SimilarProductHorizontalScrollView;
import com.uniqlo.sg.catalogue.R;
import fo.d3;
import fo.h3;
import fo.p3;
import gk.o;
import h1.k;
import hj.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kk.a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import vt.a;
import w7.d0;
import xl.t;

/* compiled from: ProductViewModel.kt */
/* loaded from: classes2.dex */
public final class i1 extends rj.d implements vm.j, SimilarProductHorizontalScrollView.a {

    @NotNull
    public final k2 A;

    @NotNull
    public final tr.b<Pair<xl.c1, xl.e1>> A0;

    @NotNull
    public final h1.o<Float> A1;

    @NotNull
    public final h1.n A2;

    @NotNull
    public final tr.b<an.o1> A3;

    @NotNull
    public final h1.o<String> A4;

    @NotNull
    public final com.uniqlo.ja.catalogue.screen.storelist.a B;

    @NotNull
    public final tr.b<b> B0;

    @NotNull
    public final h1.o<cm.a> B1;

    @NotNull
    public final h1.n B2;
    public tj.a B3;

    @NotNull
    public final h1.o<String> B4;

    @NotNull
    public final il.a C;

    @NotNull
    public final tr.b<Pair<String, String>> C0;

    @NotNull
    public final h1.p C1;

    @NotNull
    public final h1.n C2;
    public Runnable C3;

    @NotNull
    public final LinkedHashMap C4;

    @NotNull
    public final mk.c D;

    @NotNull
    public final tr.b<wm.f> D0;

    @NotNull
    public final h1.o<String> D1;

    @NotNull
    public final h1.o<String> D2;
    public String D3;

    @NotNull
    public final h1.o<Boolean> D4;

    @NotNull
    public final um.a E;

    @NotNull
    public final tr.b<Pair<String, String>> E0;

    @NotNull
    public final h1.n E1;

    @NotNull
    public final h1.n E2;
    public String E3;

    @NotNull
    public final h1.o<Boolean> E4;

    @NotNull
    public final jk.e F;

    @NotNull
    public final tr.b<an.o1> F0;

    @NotNull
    public final h1.o<String> F1;

    @NotNull
    public final h1.o<Integer> F2;
    public boolean F3;

    @NotNull
    public final h1.o<String> F4;

    @NotNull
    public final wl.f G;

    @NotNull
    public final tr.b<an.o1> G0;

    @NotNull
    public final h1.n G1;
    public boolean G2;

    @NotNull
    public final h1.n G3;

    @NotNull
    public final tr.b<xl.d> G4;

    @NotNull
    public final hj.a H;

    @NotNull
    public final tr.b<an.o1> H0;

    @NotNull
    public final h1.p H1;

    @NotNull
    public final h1.o<gk.l> H2;

    @NotNull
    public final h1.n H3;
    public xl.d H4;

    @NotNull
    public final hj.j I;

    @NotNull
    public final tr.b<an.o1> I0;

    @NotNull
    public final h1.o<String> I1;

    @NotNull
    public final tr.b<an.o1> I2;

    @NotNull
    public final h1.n I3;
    public hl.h I4;

    @NotNull
    public final gk.t J;

    @NotNull
    public final tr.b<an.o1> J0;

    @NotNull
    public final h1.o<String> J1;

    @NotNull
    public final tr.b<an.o1> J2;
    public boolean J3;
    public boolean J4;

    @NotNull
    public final hj.d K;

    @NotNull
    public final tr.b<an.o1> K0;

    @NotNull
    public final h1.o<String> K1;

    @NotNull
    public final tr.b<an.o1> K2;
    public xl.v0 K3;
    public sk.u1 K4;

    @NotNull
    public final an.a0 L;

    @NotNull
    public final tr.b<an.o1> L0;

    @NotNull
    public final h1.o<String> L1;

    @NotNull
    public final tr.b<an.o1> L2;

    @NotNull
    public final tr.b<xl.v0> L3;
    public sk.u1 L4;

    @NotNull
    public final an.f2 M;

    @NotNull
    public final tr.b<an.o1> M0;

    @NotNull
    public final h1.o<String> M1;
    public xl.m1 M2;

    @NotNull
    public final tr.b<xl.v0> M3;

    @NotNull
    public final ArrayList<hl.f> M4;

    @NotNull
    public final vk.b N;
    public final boolean N0;

    @NotNull
    public final h1.p N1;

    @NotNull
    public final h1.n N2;
    public String N3;

    @NotNull
    public final tr.b<xl.d> N4;

    @NotNull
    public final k7.b O;

    @NotNull
    public final tr.b<List<t.f>> O0;

    @NotNull
    public final h1.o<String> O1;

    @NotNull
    public final tr.b<an.o1> O2;
    public boolean O3;

    @NotNull
    public final l O4;

    @NotNull
    public final w7.b P;

    @NotNull
    public final tr.b<List<t.f>> P0;

    @NotNull
    public final h1.q P1;

    @NotNull
    public final tr.b<mm.f> P2;
    public String P3;

    @NotNull
    public final h1.n P4;

    @NotNull
    public final q8.a Q;

    @NotNull
    public final tr.b<List<t.f>> Q0;

    @NotNull
    public final h1.o<String> Q1;

    @NotNull
    public final tr.b<mm.a> Q2;

    @NotNull
    public String Q3;
    public String Q4;

    @NotNull
    public final wq.o R;

    @NotNull
    public final tr.b<xl.m1> R0;

    @NotNull
    public final h1.o<String> R1;

    @NotNull
    public final h1.n R2;

    @NotNull
    public String R3;

    @NotNull
    public final tr.b<an.o1> R4;

    @NotNull
    public final wq.o S;

    @NotNull
    public final tr.b<View> S0;

    @NotNull
    public final h1.o<String> S1;

    @NotNull
    public final h1.n S2;

    @NotNull
    public final tr.b<an.o1> S3;

    @NotNull
    public w7.d0 S4;
    public int T;

    @NotNull
    public final h1.n T0;

    @NotNull
    public final h1.n T1;

    @NotNull
    public final h1.n T2;

    @NotNull
    public final tr.b<an.o1> T3;
    public y8.a U;

    @NotNull
    public final tr.a<List<hm.g>> U0;

    @NotNull
    public final h1.n U1;

    @NotNull
    public final h1.n U2;

    @NotNull
    public final tr.b<Pair<String, String>> U3;

    @NotNull
    public final tr.b<p3> V;

    @NotNull
    public final h1.q V0;

    @NotNull
    public final h1.n V1;

    @NotNull
    public final h1.n V2;

    @NotNull
    public final tr.b<mm.e> V3;

    @NotNull
    public final tr.b<String> W;

    @NotNull
    public final h1.o<gm.a> W0;

    @NotNull
    public final h1.n W1;

    @NotNull
    public final h1.n W2;

    @NotNull
    public final tr.b<t.f> W3;

    @NotNull
    public final tr.b<xl.f1> X;

    @NotNull
    public final h1.n X0;

    @NotNull
    public final h1.n X1;

    @NotNull
    public final h1.n X2;

    @NotNull
    public final tr.b<t.f> X3;

    @NotNull
    public final tr.b<String> Y;

    @NotNull
    public final h1.n Y0;

    @NotNull
    public final h1.n Y1;

    @NotNull
    public final h1.n Y2;

    @NotNull
    public final tr.b<Pair<String, String>> Y3;

    @NotNull
    public final tr.b<an.o1> Z;

    @NotNull
    public final tr.b<an.o1> Z0;

    @NotNull
    public final h1.n Z1;

    @NotNull
    public final h1.n Z2;

    @NotNull
    public final an.x0<Unit> Z3;

    /* renamed from: a0, reason: collision with root package name */
    @NotNull
    public final tr.b<String> f34522a0;

    /* renamed from: a1, reason: collision with root package name */
    @NotNull
    public final hr.f0 f34523a1;

    /* renamed from: a2, reason: collision with root package name */
    @NotNull
    public final h1.n f34524a2;

    /* renamed from: a3, reason: collision with root package name */
    @NotNull
    public final h1.n f34525a3;

    /* renamed from: a4, reason: collision with root package name */
    @NotNull
    public final h1.n f34526a4;

    /* renamed from: b0, reason: collision with root package name */
    @NotNull
    public final tr.b<Integer> f34527b0;

    /* renamed from: b1, reason: collision with root package name */
    @NotNull
    public final tr.a<List<xl.e0>> f34528b1;

    /* renamed from: b2, reason: collision with root package name */
    @NotNull
    public final h1.n f34529b2;

    /* renamed from: b3, reason: collision with root package name */
    @NotNull
    public final h1.n f34530b3;

    /* renamed from: b4, reason: collision with root package name */
    @NotNull
    public final h1.n f34531b4;

    /* renamed from: c0, reason: collision with root package name */
    @NotNull
    public final tr.b<xl.b> f34532c0;

    /* renamed from: c1, reason: collision with root package name */
    @NotNull
    public final tr.a<List<xl.x0>> f34533c1;

    /* renamed from: c2, reason: collision with root package name */
    @NotNull
    public final h1.n f34534c2;

    /* renamed from: c3, reason: collision with root package name */
    @NotNull
    public final h1.n f34535c3;

    /* renamed from: c4, reason: collision with root package name */
    @NotNull
    public final h1.n f34536c4;

    /* renamed from: d0, reason: collision with root package name */
    @NotNull
    public final tr.b<xl.y> f34537d0;

    /* renamed from: d1, reason: collision with root package name */
    @NotNull
    public final tr.a<List<xl.t0>> f34538d1;

    /* renamed from: d2, reason: collision with root package name */
    @NotNull
    public final tr.a<List<xl.j1>> f34539d2;

    /* renamed from: d3, reason: collision with root package name */
    public String f34540d3;

    /* renamed from: d4, reason: collision with root package name */
    @NotNull
    public final h1.n f34541d4;

    @NotNull
    public final tr.b<an.o1> e0;

    /* renamed from: e1, reason: collision with root package name */
    @NotNull
    public final ArrayList f34542e1;

    /* renamed from: e2, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f34543e2;

    /* renamed from: e3, reason: collision with root package name */
    @NotNull
    public final tr.b<yr.l<String, String, Integer>> f34544e3;

    /* renamed from: e4, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f34545e4;

    /* renamed from: f0, reason: collision with root package name */
    @NotNull
    public final tr.b<an.o1> f34546f0;

    /* renamed from: f1, reason: collision with root package name */
    @NotNull
    public final ArrayList f34547f1;

    /* renamed from: f2, reason: collision with root package name */
    public boolean f34548f2;

    /* renamed from: f3, reason: collision with root package name */
    public int f34549f3;

    /* renamed from: f4, reason: collision with root package name */
    @NotNull
    public final h1.n f34550f4;

    @NotNull
    public final tr.b<an.o1> g0;

    /* renamed from: g1, reason: collision with root package name */
    @NotNull
    public final ArrayList f34551g1;

    /* renamed from: g2, reason: collision with root package name */
    @NotNull
    public final h1.o<Boolean> f34552g2;

    /* renamed from: g3, reason: collision with root package name */
    @NotNull
    public final h1.o<Integer> f34553g3;

    @NotNull
    public final h1.n g4;

    /* renamed from: h0, reason: collision with root package name */
    @NotNull
    public final tr.b<hm.g> f34554h0;

    /* renamed from: h1, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f34555h1;

    /* renamed from: h2, reason: collision with root package name */
    public boolean f34556h2;

    /* renamed from: h3, reason: collision with root package name */
    public String f34557h3;

    /* renamed from: h4, reason: collision with root package name */
    @NotNull
    public final h1.n f34558h4;

    /* renamed from: i0, reason: collision with root package name */
    @NotNull
    public final tr.b<a> f34559i0;

    /* renamed from: i1, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f34560i1;

    /* renamed from: i2, reason: collision with root package name */
    public final boolean f34561i2;

    /* renamed from: i3, reason: collision with root package name */
    public String f34562i3;

    /* renamed from: i4, reason: collision with root package name */
    @NotNull
    public final h1.n f34563i4;

    /* renamed from: j0, reason: collision with root package name */
    @NotNull
    public final tr.b<String> f34564j0;

    /* renamed from: j1, reason: collision with root package name */
    @NotNull
    public final h1.o<xl.e0> f34565j1;

    /* renamed from: j2, reason: collision with root package name */
    @NotNull
    public final ArrayList f34566j2;

    /* renamed from: j3, reason: collision with root package name */
    public String f34567j3;

    /* renamed from: j4, reason: collision with root package name */
    @NotNull
    public final h1.n f34568j4;

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    public final tr.b<an.o1> f34569k0;

    /* renamed from: k1, reason: collision with root package name */
    @NotNull
    public final h1.o<xl.x0> f34570k1;

    /* renamed from: k2, reason: collision with root package name */
    @NotNull
    public final h1.l f34571k2;

    /* renamed from: k3, reason: collision with root package name */
    public String f34572k3;

    /* renamed from: k4, reason: collision with root package name */
    public boolean f34573k4;

    /* renamed from: l0, reason: collision with root package name */
    @NotNull
    public final tr.b<an.o1> f34574l0;

    /* renamed from: l1, reason: collision with root package name */
    @NotNull
    public final h1.o<xl.t0> f34575l1;

    /* renamed from: l2, reason: collision with root package name */
    @NotNull
    public final h1.l f34576l2;

    /* renamed from: l3, reason: collision with root package name */
    public Integer f34577l3;

    /* renamed from: l4, reason: collision with root package name */
    @NotNull
    public final h1.n f34578l4;

    /* renamed from: m0, reason: collision with root package name */
    @NotNull
    public final tr.b<Pair<String, String>> f34579m0;

    /* renamed from: m1, reason: collision with root package name */
    public String f34580m1;

    /* renamed from: m2, reason: collision with root package name */
    @NotNull
    public final h1.l f34581m2;

    /* renamed from: m3, reason: collision with root package name */
    public String f34582m3;
    public boolean m4;

    /* renamed from: n0, reason: collision with root package name */
    @NotNull
    public final tr.b<an.o1> f34583n0;

    /* renamed from: n1, reason: collision with root package name */
    public String f34584n1;

    /* renamed from: n2, reason: collision with root package name */
    @NotNull
    public final h1.o<gk.r> f34585n2;

    /* renamed from: n3, reason: collision with root package name */
    @NotNull
    public final h1.o<Integer> f34586n3;

    /* renamed from: n4, reason: collision with root package name */
    public xl.p0 f34587n4;

    /* renamed from: o0, reason: collision with root package name */
    @NotNull
    public final tr.b<an.o1> f34588o0;

    /* renamed from: o1, reason: collision with root package name */
    public String f34589o1;

    /* renamed from: o2, reason: collision with root package name */
    @NotNull
    public final h1.n f34590o2;

    /* renamed from: o3, reason: collision with root package name */
    @NotNull
    public final tr.b<String> f34591o3;

    /* renamed from: o4, reason: collision with root package name */
    public xl.c0 f34592o4;

    /* renamed from: p0, reason: collision with root package name */
    @NotNull
    public final tr.b<String> f34593p0;

    /* renamed from: p1, reason: collision with root package name */
    public Integer f34594p1;

    /* renamed from: p2, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f34595p2;

    /* renamed from: p3, reason: collision with root package name */
    @NotNull
    public final tr.b<String> f34596p3;

    /* renamed from: p4, reason: collision with root package name */
    @NotNull
    public final ArrayList f34597p4;

    /* renamed from: q0, reason: collision with root package name */
    @NotNull
    public final tr.b<an.o1> f34598q0;

    /* renamed from: q1, reason: collision with root package name */
    public Integer f34599q1;

    /* renamed from: q2, reason: collision with root package name */
    @NotNull
    public final tr.a<List<xl.k>> f34600q2;

    /* renamed from: q3, reason: collision with root package name */
    @NotNull
    public final tr.b<Integer> f34601q3;

    /* renamed from: q4, reason: collision with root package name */
    public boolean f34602q4;

    /* renamed from: r0, reason: collision with root package name */
    @NotNull
    public final tr.b<Pair<Boolean, Boolean>> f34603r0;
    public Integer r1;

    /* renamed from: r2, reason: collision with root package name */
    @NotNull
    public final tr.a<List<xl.r1>> f34604r2;

    /* renamed from: r3, reason: collision with root package name */
    public xl.y f34605r3;

    /* renamed from: r4, reason: collision with root package name */
    public boolean f34606r4;

    /* renamed from: s0, reason: collision with root package name */
    @NotNull
    public final tr.b<an.o1> f34607s0;

    /* renamed from: s1, reason: collision with root package name */
    @NotNull
    public final h1.l f34608s1;

    /* renamed from: s2, reason: collision with root package name */
    @NotNull
    public final tr.a<Pair<xl.d1, xl.d1>> f34609s2;

    /* renamed from: s3, reason: collision with root package name */
    @NotNull
    public final tr.b<String> f34610s3;

    /* renamed from: s4, reason: collision with root package name */
    @NotNull
    public final an.x0<Unit> f34611s4;

    /* renamed from: t0, reason: collision with root package name */
    @NotNull
    public final tr.b<Integer> f34612t0;

    @NotNull
    public final h1.l t1;

    /* renamed from: t2, reason: collision with root package name */
    @NotNull
    public final h1.n f34613t2;

    /* renamed from: t3, reason: collision with root package name */
    @NotNull
    public final tr.b<String> f34614t3;

    /* renamed from: t4, reason: collision with root package name */
    @NotNull
    public final an.y0<Unit, fo.h0> f34615t4;

    /* renamed from: u0, reason: collision with root package name */
    @NotNull
    public final tr.b<RegistrationItem> f34616u0;

    /* renamed from: u1, reason: collision with root package name */
    public int f34617u1;

    /* renamed from: u2, reason: collision with root package name */
    @NotNull
    public final h1.l<xl.m1> f34618u2;

    /* renamed from: u3, reason: collision with root package name */
    public a.b f34619u3;

    /* renamed from: u4, reason: collision with root package name */
    @NotNull
    public final h1.n f34620u4;

    /* renamed from: v0, reason: collision with root package name */
    @NotNull
    public final tr.b<Boolean> f34621v0;

    /* renamed from: v1, reason: collision with root package name */
    public Integer f34622v1;

    /* renamed from: v2, reason: collision with root package name */
    @NotNull
    public final h1.l<xl.m1> f34623v2;

    /* renamed from: v3, reason: collision with root package name */
    public boolean f34624v3;

    @NotNull
    public final h1.l v4;

    /* renamed from: w0, reason: collision with root package name */
    @NotNull
    public final tr.b<Pair<xl.p, Boolean>> f34625w0;

    /* renamed from: w1, reason: collision with root package name */
    @NotNull
    public final h1.o<xl.u> f34626w1;

    /* renamed from: w2, reason: collision with root package name */
    @NotNull
    public final h1.n f34627w2;

    /* renamed from: w3, reason: collision with root package name */
    public boolean f34628w3;

    /* renamed from: w4, reason: collision with root package name */
    @NotNull
    public final tr.b<xl.l1> f34629w4;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final Application f34630x;

    /* renamed from: x0, reason: collision with root package name */
    @NotNull
    public final tr.b<xl.m0> f34631x0;

    /* renamed from: x1, reason: collision with root package name */
    @NotNull
    public final h1.o<xl.v> f34632x1;

    /* renamed from: x2, reason: collision with root package name */
    @NotNull
    public final h1.n f34633x2;

    /* renamed from: x3, reason: collision with root package name */
    public final long f34634x3;

    /* renamed from: x4, reason: collision with root package name */
    public xl.l1 f34635x4;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final wl.b0 f34636y;

    /* renamed from: y0, reason: collision with root package name */
    @NotNull
    public final tr.b<xl.j1> f34637y0;

    /* renamed from: y1, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f34638y1;

    /* renamed from: y2, reason: collision with root package name */
    @NotNull
    public final tr.a<Boolean> f34639y2;

    /* renamed from: y3, reason: collision with root package name */
    @NotNull
    public final tr.b<an.o1> f34640y3;

    /* renamed from: y4, reason: collision with root package name */
    @NotNull
    public final xq.a f34641y4;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final bm.b f34642z;

    /* renamed from: z0, reason: collision with root package name */
    @NotNull
    public wm.e f34643z0;

    /* renamed from: z1, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f34644z1;

    /* renamed from: z2, reason: collision with root package name */
    @NotNull
    public final tr.a<Boolean> f34645z2;

    /* renamed from: z3, reason: collision with root package name */
    @NotNull
    public final h1.n f34646z3;

    /* renamed from: z4, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f34647z4;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a FIND_IN_STORE = new a("FIND_IN_STORE", 0);
        public static final a STORE_INVENTORY_PURCHASE = new a("STORE_INVENTORY_PURCHASE", 1);

        private static final /* synthetic */ a[] $values() {
            return new a[]{FIND_IN_STORE, STORE_INVENTORY_PURCHASE};
        }

        static {
            a[] $values = $values();
            $VALUES = $values;
            $ENTRIES = fs.b.a($values);
        }

        private a(String str, int i10) {
        }

        @NotNull
        public static fs.a<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class a0 extends ms.j implements Function1<xl.a1, Unit> {
        public a0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(xl.a1 a1Var) {
            String str;
            xl.a1 it = a1Var;
            Intrinsics.checkNotNullParameter(it, "it");
            i1 i1Var = i1.this;
            i1Var.f34604r2.c(zr.z.I(it.f35805a, 20));
            List<xl.r1> list = it.f35805a;
            if (!list.isEmpty()) {
                hj.a.b(i1Var.H, "Styling", "Display", "StyleHint", list.size(), i1Var.D3, null, null, null, null, null, null, null, null, null, 130992);
                hj.j jVar = i1Var.I;
                xl.y yVar = i1Var.f34605r3;
                if (yVar != null) {
                    str = yVar.f36174b;
                } else {
                    str = null;
                }
                hj.j.t(jVar, "stylehint", "display_styling", null, null, null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048540);
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: BindingExt.kt */
    /* loaded from: classes2.dex */
    public static final class a1 extends k.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h1.k f34649a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ i1 f34650b;

        public a1(h1.o oVar, i1 i1Var) {
            this.f34649a = oVar;
            this.f34650b = i1Var;
        }

        @Override // h1.k.a
        public final void e(int i10, @NotNull h1.k sender) {
            Intrinsics.checkNotNullParameter(sender, "sender");
            if (sender instanceof h1.o) {
                i1 i1Var = this.f34650b;
                h1.n nVar = i1Var.A2;
                Integer num = i1Var.f34553g3.f15070b;
                boolean z10 = true;
                if (num == null) {
                    num = 1;
                }
                if (num.intValue() <= 1) {
                    z10 = false;
                }
                nVar.s(z10);
                return;
            }
            StringBuilder o10 = a0.f.o("onPropertyChanged called with sender: ", sender.getClass().getSimpleName(), " which is not holder of listener: ");
            o10.append(this.f34649a);
            throw new IllegalStateException(o10.toString());
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f34651a;

        /* renamed from: b, reason: collision with root package name */
        public final String f34652b;

        /* renamed from: c, reason: collision with root package name */
        public final String f34653c;

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final xl.e1 f34654d;

        public b(@NotNull String productId, String str, String str2, @NotNull xl.e1 type) {
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(type, "type");
            this.f34651a = productId;
            this.f34652b = str;
            this.f34653c = str2;
            this.f34654d = type;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.a(this.f34651a, bVar.f34651a) && Intrinsics.a(this.f34652b, bVar.f34652b) && Intrinsics.a(this.f34653c, bVar.f34653c) && this.f34654d == bVar.f34654d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode;
            int hashCode2 = this.f34651a.hashCode() * 31;
            int i10 = 0;
            String str = this.f34652b;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = (hashCode2 + hashCode) * 31;
            String str2 = this.f34653c;
            if (str2 != null) {
                i10 = str2.hashCode();
            }
            return this.f34654d.hashCode() + ((i11 + i10) * 31);
        }

        @NotNull
        public final String toString() {
            return "StylingParam(productId=" + this.f34651a + ", l1Id=" + this.f34652b + ", l2Id=" + this.f34653c + ", type=" + this.f34654d + ")";
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class b0 extends ms.j implements Function1<xl.f0, Unit> {
        public b0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(xl.f0 f0Var) {
            gk.l lVar;
            xl.f0 it = f0Var;
            Intrinsics.checkNotNullParameter(it, "it");
            i1 i1Var = i1.this;
            i1Var.X2.s(it.h);
            i1Var.f34558h4.s(it.f35869c);
            i1Var.f34563i4.s(it.f35872f);
            h1.n nVar = i1Var.f34550f4;
            boolean z10 = it.f35873g;
            nVar.s(z10);
            i1Var.g4.s(!z10);
            i1Var.f34639y2.c(Boolean.valueOf(it.f35870d));
            i1Var.f34529b2.s(it.f35874i);
            i1Var.f34534c2.s(true);
            if (!i1Var.L.G0()) {
                if (it.f35868b > 0 && i1Var.c0()) {
                    lVar = gk.l.RECOMMEND;
                } else {
                    lVar = gk.l.NEAREST;
                }
                i1Var.H2.s(lVar);
                i1Var.O();
            }
            i1Var.m4 = it.f35867a;
            vt.a.f33658a.f("productFeatureFlags: " + it, new Object[0]);
            i1Var.H();
            return Unit.f21786a;
        }
    }

    /* compiled from: BindingExt.kt */
    /* loaded from: classes2.dex */
    public static final class b1 extends k.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h1.k f34656a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ i1 f34657b;

        public b1(h1.o oVar, i1 i1Var) {
            this.f34656a = oVar;
            this.f34657b = i1Var;
        }

        @Override // h1.k.a
        public final void e(int i10, @NotNull h1.k sender) {
            Integer num;
            boolean z10;
            Intrinsics.checkNotNullParameter(sender, "sender");
            if (sender instanceof h1.o) {
                i1 i1Var = this.f34657b;
                h1.n nVar = i1Var.B2;
                xl.v vVar = i1Var.f34632x1.f15070b;
                if (vVar != null) {
                    num = Integer.valueOf(vVar.f36147a);
                } else {
                    num = null;
                }
                if (num != null && num.intValue() != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                nVar.s(z10);
                return;
            }
            StringBuilder o10 = a0.f.o("onPropertyChanged called with sender: ", sender.getClass().getSimpleName(), " which is not holder of listener: ");
            o10.append(this.f34656a);
            throw new IllegalStateException(o10.toString());
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class c {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34658a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f34659b;

        /* renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f34660c;

        static {
            int[] iArr = new int[gk.r.values().length];
            try {
                iArr[gk.r.IN_STOCK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[gk.r.LOW_STOCK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[gk.r.OUT_OF_STOCK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f34658a = iArr;
            int[] iArr2 = new int[gm.a.values().length];
            try {
                iArr2[gm.a.LIKE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[gm.a.REPORT_ABUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f34659b = iArr2;
            int[] iArr3 = new int[xl.e1.values().length];
            try {
                iArr3[xl.e1.BOOK.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[xl.e1.HINT.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            f34660c = iArr3;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class c0 extends ms.j implements Function1<an.o1, Unit> {
        public c0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            an.o1 it = o1Var;
            Intrinsics.checkNotNullParameter(it, "it");
            i1 i1Var = i1.this;
            if (!i1Var.R2.f15069b || !i1Var.S2.f15069b) {
                i1Var.A.f3();
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class d<T, R> implements yq.j {
        public d() {
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            gk.o it = (gk.o) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            return i1.this.w(it);
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class d0 extends ms.j implements Function1<xl.l1, Unit> {
        public d0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(xl.l1 l1Var) {
            boolean z10;
            xl.l1 storeBannerRemoteConfig = l1Var;
            Intrinsics.checkNotNullParameter(storeBannerRemoteConfig, "storeBannerRemoteConfig");
            if (storeBannerRemoteConfig.f35977b) {
                if (storeBannerRemoteConfig.f35979d.length() > 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    i1 i1Var = i1.this;
                    i1Var.getClass();
                    Intrinsics.checkNotNullParameter(storeBannerRemoteConfig, "<set-?>");
                    i1Var.f34635x4 = storeBannerRemoteConfig;
                    xl.a aVar = storeBannerRemoteConfig.f35976a;
                    boolean isEmpty = aVar.a().isEmpty();
                    k2 k2Var = i1Var.A;
                    if (isEmpty) {
                        k2Var.b2();
                    } else {
                        Iterator<xl.m1> it = i1Var.f34618u2.iterator();
                        while (it.hasNext()) {
                            if (zr.z.p(aVar.a(), it.next().h)) {
                                k2Var.b2();
                            }
                        }
                    }
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final e f34664a = new e();

        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Throwable it = th2;
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class e0 extends ms.j implements Function1<xl.c, Unit> {
        public e0() {
            super(1);
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0031, code lost:
        
            if (r5.f35837a.contains(r1.f35978c) == false) goto L18;
         */
        @Override // kotlin.jvm.functions.Function1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Unit invoke(xl.c cVar) {
            boolean z10;
            xl.c it = cVar;
            Intrinsics.checkNotNullParameter(it, "it");
            i1 i1Var = i1.this;
            xl.l1 l1Var = i1Var.f34635x4;
            if (l1Var != null) {
                if (l1Var.f35978c.length() > 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    if (!it.f35837a.isEmpty()) {
                        xl.l1 l1Var2 = i1Var.f34635x4;
                        if (l1Var2 == null) {
                            Intrinsics.k("storeInfoBanner");
                            throw null;
                        }
                    }
                    xl.l1 l1Var3 = i1Var.f34635x4;
                    if (l1Var3 != null) {
                        i1Var.A.X0(l1Var3.f35978c);
                        xl.l1 l1Var4 = i1Var.f34635x4;
                        if (l1Var4 != null) {
                            i1Var.f34629w4.c(l1Var4);
                        } else {
                            Intrinsics.k("storeInfoBanner");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("storeInfoBanner");
                        throw null;
                    }
                }
                return Unit.f21786a;
            }
            Intrinsics.k("storeInfoBanner");
            throw null;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function1<Boolean, Unit> {
        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            Boolean isGarmentSupportEnabled = bool;
            Intrinsics.checkNotNullParameter(isGarmentSupportEnabled, "isGarmentSupportEnabled");
            boolean booleanValue = isGarmentSupportEnabled.booleanValue();
            i1 i1Var = i1.this;
            if (booleanValue) {
                hr.h0 r10 = i1Var.f34636y.h().r(i1Var.R);
                Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                or.a.a(or.c.h(r10, r1.f34764a, null, new u1(i1Var), 2), i1Var.f29715i);
                i1Var.f34526a4.s(true);
                i1Var.f34536c4.s(false);
                i1Var.f34531b4.s(true);
                i1Var.f34545e4.s(i1Var.J.a(R.string.text_size_recommendation_recommend_size, "-"));
            } else {
                i1Var.f34526a4.s(false);
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class f0 extends ms.j implements Function1<Boolean, Unit> {
        public f0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            boolean booleanValue = bool.booleanValue();
            i1 i1Var = i1.this;
            if (!booleanValue) {
                i1Var.f34624v3 = true;
            } else {
                i1Var.f34628w3 = true;
                i1Var.Z();
                i1Var.D1();
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class g extends ms.j implements Function1<fo.h0, Unit> {
        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(fo.h0 h0Var) {
            double d5;
            fo.h0 item = h0Var;
            Intrinsics.checkNotNullParameter(item, "productDataItem");
            hj.j jVar = i1.this.I;
            jVar.getClass();
            Intrinsics.checkNotNullParameter(item, "item");
            Bundle a10 = r0.d.a(new Pair("item_id", item.f14085a), new Pair("item_name", item.f14086b), new Pair("item_category3", item.f14088d), new Pair("item_category4", item.f14089e));
            Double d10 = kotlin.text.l.d(item.f14087c);
            if (d10 != null) {
                d5 = d10.doubleValue();
            } else {
                d5 = 0.0d;
            }
            jVar.d(r0.d.a(new Pair("currency", jVar.f15951c.D()), new Pair("value", Double.valueOf(d5)), new Pair("items", a10)), "view_item");
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class g0 extends ms.j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final g0 f34669a = new g0();

        public g0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Throwable it = th2;
            Intrinsics.checkNotNullParameter(it, "it");
            vt.a.f33658a.b(a0.a.k("error: ", it.getMessage()), new Object[0]);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class h extends ms.j implements Function0<Unit> {
        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            i1.this.S1();
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class h0 extends ms.j implements Function1<an.o1, Unit> {
        public h0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            an.o1 it = o1Var;
            Intrinsics.checkNotNullParameter(it, "it");
            i1.this.R4.c(an.o1.f1589a);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class i extends ms.j implements Function1<Long, Unit> {
        public i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Long l10) {
            Long it = l10;
            Intrinsics.checkNotNullParameter(it, "it");
            long currentTimeMillis = System.currentTimeMillis() - it.longValue();
            long longValue = it.longValue();
            i1 i1Var = i1.this;
            if (longValue == 0 || currentTimeMillis > i1Var.f34634x3) {
                i1Var.F.y2();
                i1Var.F.P0();
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class i0 extends ms.j implements Function1<Pair<? extends wk.a, ? extends IqChatSetting>, Unit> {

        /* compiled from: ProductViewModel.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f34674a;

            static {
                int[] iArr = new int[IqChatSetting.values().length];
                try {
                    iArr[IqChatSetting.SHOW_ICON_AND_MESSAGE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[IqChatSetting.SHOW_ICON_ONLY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[IqChatSetting.OFF.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f34674a = iArr;
            }
        }

        public i0() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends wk.a, ? extends IqChatSetting> pair) {
            String string;
            Pair<? extends wk.a, ? extends IqChatSetting> pair2 = pair;
            Intrinsics.checkNotNullParameter(pair2, "<name for destructuring parameter 0>");
            wk.a aVar = (wk.a) pair2.f21784a;
            int i10 = a.f34674a[((IqChatSetting) pair2.f21785b).ordinal()];
            i1 i1Var = i1.this;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        h1.o<Boolean> oVar = i1Var.f29723q;
                        Boolean bool = Boolean.FALSE;
                        oVar.s(bool);
                        i1Var.f29724r.c(bool);
                        i1Var.x();
                    }
                } else {
                    i1Var.f29723q.s(Boolean.valueOf(aVar.f34371a.getShow()));
                    i1Var.f29724r.c(Boolean.valueOf(aVar.f34371a.getShow()));
                    i1Var.x();
                }
            } else {
                i1Var.f29723q.s(Boolean.valueOf(aVar.f34371a.getShow()));
                Icon icon = aVar.f34371a;
                i1Var.f29724r.c(Boolean.valueOf(icon.getShow()));
                if (icon.getShow()) {
                    Bubble bubble = aVar.f34372b;
                    if (bubble.getShow()) {
                        if (lj.o0.f(bubble.getBubbleText())) {
                            string = bubble.getBubbleText();
                        } else {
                            string = i1Var.f34630x.getString(R.string.text_app_iq_chat_default_wording);
                            Intrinsics.c(string);
                        }
                        i1Var.F(string);
                    }
                }
                i1Var.x();
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class j extends ms.j implements Function0<Unit> {
        public j() {
            super(0);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Unit invoke() {
            List<xl.v> list;
            int i10;
            boolean z10;
            Map<String, xl.u> map;
            String str;
            i1 i1Var = i1.this;
            xl.y yVar = i1Var.f34605r3;
            Object obj = null;
            if (yVar != null && (map = yVar.D) != null) {
                xl.y0 W0 = i1Var.W0();
                if (W0 != null) {
                    str = W0.f36202c;
                } else {
                    str = null;
                }
                xl.u uVar = map.get(str);
                if (uVar != null) {
                    list = uVar.f36138e;
                    if (list == null) {
                        list = zr.b0.f39229a;
                    }
                    h1.l lVar = i1Var.f34608s1;
                    lj.i0.a(lVar, list);
                    if (i1Var.f34577l3 != null) {
                        Iterator it = lVar.iterator();
                        while (true) {
                            i10 = 0;
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            Integer num = i1Var.f34577l3;
                            int i11 = ((xl.v) next).f36147a;
                            if (num != null && num.intValue() == i11) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10) {
                                obj = next;
                                break;
                            }
                        }
                        if (obj != null) {
                            xl.v vVar = (xl.v) obj;
                            i1Var.f34617u1 = lVar.indexOf(vVar);
                            Iterator<String> it2 = vVar.f36151e.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (Intrinsics.a(i1Var.f34582m3, it2.next())) {
                                        break;
                                    }
                                    i10++;
                                } else {
                                    i10 = -1;
                                    break;
                                }
                            }
                            i1Var.f34622v1 = Integer.valueOf(i10);
                        } else {
                            throw new IllegalStateException("Required value was null.".toString());
                        }
                    }
                    hj.a.b(i1Var.H, "Products", "Display", "Alteration", 0L, i1Var.D3, null, null, null, null, null, null, null, null, null, 131000);
                    return Unit.f21786a;
                }
            }
            list = null;
            if (list == null) {
            }
            h1.l lVar2 = i1Var.f34608s1;
            lj.i0.a(lVar2, list);
            if (i1Var.f34577l3 != null) {
            }
            hj.a.b(i1Var.H, "Products", "Display", "Alteration", 0L, i1Var.D3, null, null, null, null, null, null, null, null, null, 131000);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class j0 extends ms.j implements Function1<mm.f, Unit> {
        public j0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(mm.f fVar) {
            mm.f it = fVar;
            Intrinsics.checkNotNullParameter(it, "it");
            i1.this.P2.c(it);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class k extends ms.j implements Function1<yr.l<? extends String, ? extends jk.c, ? extends Boolean>, Unit> {
        public k() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(yr.l<? extends String, ? extends jk.c, ? extends Boolean> lVar) {
            yr.l<? extends String, ? extends jk.c, ? extends Boolean> it = lVar;
            Intrinsics.checkNotNullParameter(it, "it");
            i1 i1Var = i1.this;
            boolean z10 = i1Var.f34628w3;
            tr.b<xl.d> bVar = i1Var.G4;
            tr.b<String> bVar2 = i1Var.f34610s3;
            if (z10 && ((Boolean) it.f37749c).booleanValue()) {
                jk.c cVar = (jk.c) it.f37748b;
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(cVar.f20338c);
                arrayList.addAll(cVar.f20337b);
                arrayList.addAll(cVar.f20336a);
                long currentTimeMillis = System.currentTimeMillis();
                Iterator it2 = arrayList.iterator();
                long j10 = Long.MAX_VALUE;
                int i10 = -1;
                int i11 = 0;
                while (true) {
                    a.b bVar3 = null;
                    Long l10 = null;
                    if (it2.hasNext()) {
                        Object next = it2.next();
                        int i12 = i11 + 1;
                        if (i11 >= 0) {
                            a.b bVar4 = (a.b) next;
                            if (!bVar4.f21426j) {
                                Date date = bVar4.f21421d;
                                if (date != null) {
                                    l10 = Long.valueOf(date.getTime());
                                }
                                Intrinsics.c(l10);
                                if (l10.longValue() > currentTimeMillis && date.getTime() < j10) {
                                    j10 = date.getTime();
                                    i10 = i11;
                                }
                            }
                            i11 = i12;
                        } else {
                            zr.p.h();
                            throw null;
                        }
                    } else {
                        if (i10 != -1) {
                            bVar3 = (a.b) arrayList.get(i10);
                        }
                        a.b bVar5 = bVar3;
                        if (bVar5 != null) {
                            Intrinsics.checkNotNullParameter(bVar5, "<set-?>");
                            i1Var.f34619u3 = bVar5;
                            i1Var.f34624v3 = false;
                            bVar2.c(bVar5.f21418a);
                        } else {
                            i1Var.f34624v3 = true;
                            bVar2.c("");
                            xl.d dVar = i1Var.H4;
                            if (dVar != null) {
                                bVar.c(dVar);
                            }
                        }
                    }
                }
            } else {
                i1Var.f34624v3 = true;
                bVar2.c("");
                xl.d dVar2 = i1Var.H4;
                if (dVar2 != null) {
                    bVar.c(dVar2);
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class k0 extends ms.j implements Function1<mm.a, Unit> {
        public k0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(mm.a aVar) {
            mm.a it = aVar;
            Intrinsics.checkNotNullParameter(it, "it");
            i1.this.Q2.c(it);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class l extends ms.j implements Function1<Integer, Unit> {
        public l() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Integer num) {
            i1.this.f34553g3.s(Integer.valueOf(num.intValue()));
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class l0 extends ms.j implements Function1<an.o1, Unit> {
        public l0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            an.o1 it = o1Var;
            Intrinsics.checkNotNullParameter(it, "it");
            i1 i1Var = i1.this;
            i1Var.N2.s(false);
            i1Var.O2.c(an.o1.f1589a);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class m<T> implements yq.e {
        public m() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            an.o1 it = (an.o1) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            i1 i1Var = i1.this;
            if (!i1Var.c0()) {
                i1Var.f34613t2.s(false);
            }
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class m0 extends ms.j implements Function1<Pair<? extends an.o1, ? extends mm.e>, Unit> {
        public m0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends an.o1, ? extends mm.e> pair) {
            Pair<? extends an.o1, ? extends mm.e> it = pair;
            Intrinsics.checkNotNullParameter(it, "it");
            i1.this.V3.c(it.f21785b);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class n<T> implements yq.e {

        /* compiled from: ProductViewModel.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f34684a;

            static {
                int[] iArr = new int[o.a.values().length];
                try {
                    iArr[o.a.LOCATION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[o.a.GPS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[o.a.INVENTORY.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[o.a.OFFLINE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f34684a = iArr;
            }
        }

        public n() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            int i10;
            xl.m1 m1Var;
            o.a failureType = (o.a) obj;
            Intrinsics.checkNotNullParameter(failureType, "failureType");
            vt.a.f33658a.g("store: error: " + failureType, new Object[0]);
            int i11 = a.f34684a[failureType.ordinal()];
            i1 i1Var = i1.this;
            if (i11 != 1 && i11 != 2) {
                if (i11 != 3 && i11 == 4) {
                    i10 = R.string.text_no_internet_connection;
                } else {
                    i10 = R.string.text_error_failed_get_product_inventory;
                }
            } else {
                i1Var.H2.s(gk.l.NEAREST);
                i10 = R.string.text_error_failed_get_location;
            }
            if (!lj.h.c(i1Var.f34623v2)) {
                xl.m1 m1Var2 = (xl.m1) zr.z.A(i1Var.f34623v2);
                if (m1Var2 != null) {
                    m1Var = xl.m1.a(m1Var2, null, Integer.valueOf(i10), Integer.valueOf(R.drawable.ic_storeinventory_unavailable), null, null, 499);
                } else {
                    m1Var = null;
                }
            } else {
                m1Var = new xl.m1("", "", Integer.valueOf(i10), Integer.valueOf(R.drawable.ic_storeinventory_unavailable), null, null, 496);
            }
            h1.l<xl.m1> lVar = i1Var.f34618u2;
            lVar.clear();
            boolean c02 = i1Var.c0();
            if (c02) {
                boolean z10 = i1Var.f34613t2.f15069b;
                h1.o<Integer> oVar = i1Var.F2;
                if (z10) {
                    oVar.s(Integer.valueOf(R.string.text_no_store_available_for_recommendation_message_01));
                } else if (!z10) {
                    oVar.s(Integer.valueOf(R.string.text_find_in_store_unavailable_product_description01));
                }
                i1Var.T2.s(false);
            } else if (!c02) {
                lVar.add(m1Var);
            }
            i1Var.I2.c(an.o1.f1589a);
            i1Var.A2.s(false);
            i1Var.B2.s(false);
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class n0 extends ms.j implements Function1<Boolean, Unit> {
        public n0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            Boolean isLoading = bool;
            Intrinsics.checkNotNullParameter(isLoading, "isLoading");
            i1.this.E2.s(isLoading.booleanValue());
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class o<T> implements yq.e {
        public o() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            an.o1 it = (an.o1) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            i1 i1Var = i1.this;
            i1Var.f34618u2.clear();
            i1Var.I2.c(an.o1.f1589a);
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class o0 extends ms.j implements Function1<qm.b, Unit> {
        public o0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(qm.b bVar) {
            List<String> list;
            qm.b it = bVar;
            Intrinsics.checkNotNullParameter(it, "it");
            i1 i1Var = i1.this;
            i1Var.f34620u4.s(it.f28554a);
            h1.l lVar = i1Var.v4;
            lVar.clear();
            qm.a aVar = it.f28555b;
            if (aVar != null) {
                list = aVar.a();
            } else {
                list = null;
            }
            if (list == null) {
                list = zr.b0.f39229a;
            }
            lVar.addAll(list);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class p<T> implements yq.e {
        public p() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            tj.a it = (tj.a) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            i1 i1Var = i1.this;
            i1Var.B3 = it;
            if (it.f31711c) {
                Runnable runnable = i1Var.C3;
                if (runnable != null) {
                    runnable.run();
                }
                i1Var.C3 = null;
            }
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class p0 extends ms.j implements Function1<Pair<? extends Boolean, ? extends Boolean>, Unit> {
        public p0() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends Boolean, ? extends Boolean> pair) {
            boolean z10;
            Pair<? extends Boolean, ? extends Boolean> it = pair;
            Intrinsics.checkNotNullParameter(it, "it");
            h1.n nVar = i1.this.f34627w2;
            A a10 = it.f21784a;
            Intrinsics.checkNotNullExpressionValue(a10, "<get-first>(...)");
            if (((Boolean) a10).booleanValue()) {
                B b9 = it.f21785b;
                Intrinsics.checkNotNullExpressionValue(b9, "<get-second>(...)");
                if (((Boolean) b9).booleanValue()) {
                    z10 = true;
                    nVar.s(z10);
                    return Unit.f21786a;
                }
            }
            z10 = false;
            nVar.s(z10);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class q<T> implements yq.e {
        public q() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            hm.e it = (hm.e) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            i1 i1Var = i1.this;
            i1Var.V0.s(it.f16000a);
            i1Var.W0.s(it.f16001b);
            i1Var.X0.s(it.f16002c);
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class q0 extends ms.j implements Function1<am.f, Unit> {
        public q0() {
            super(1);
        }

        /* JADX WARN: Removed duplicated region for block: B:38:0x0114  */
        @Override // kotlin.jvm.functions.Function1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Unit invoke(am.f fVar) {
            int i10;
            String str;
            String str2;
            String str3;
            int i11;
            float f10;
            String str4;
            List<xl.g0> list;
            String str5;
            String str6;
            String str7;
            String str8;
            String str9;
            String str10;
            am.f it = fVar;
            Intrinsics.checkNotNullParameter(it, "it");
            i1 i1Var = i1.this;
            i1Var.getClass();
            Integer num = it.f1259b;
            if (num != null) {
                i10 = num.intValue();
            } else {
                i10 = 0;
            }
            ArrayList b9 = it.b();
            ArrayList arrayList = new ArrayList(zr.q.i(b9));
            Iterator it2 = b9.iterator();
            while (it2.hasNext()) {
                am.c cVar = (am.c) it2.next();
                String str11 = cVar.f1209a;
                if (str11 == null) {
                    str = "";
                } else {
                    str = str11;
                }
                String str12 = cVar.f1212d;
                if (str12 == null) {
                    str2 = "";
                } else {
                    str2 = str12;
                }
                float f11 = cVar.f1210b;
                boolean z10 = cVar.f1211c;
                String str13 = cVar.f1213e;
                if (str13 == null) {
                    str3 = "";
                } else {
                    str3 = str13;
                }
                String str14 = cVar.f1214f;
                String str15 = cVar.f1215g;
                String str16 = cVar.h;
                List<String> list2 = cVar.f1216i;
                Iterator it3 = it2;
                Integer num2 = cVar.f1223p;
                if (num2 != null) {
                    i11 = num2.intValue();
                } else {
                    i11 = 0;
                }
                int i12 = i11;
                String str17 = cVar.f1230x;
                Float f12 = cVar.f1222o;
                if (f12 != null) {
                    f10 = f12.floatValue();
                } else {
                    f10 = 0.0f;
                }
                float f13 = f10;
                String str18 = cVar.f1217j;
                String str19 = cVar.f1218k;
                i1 i1Var2 = i1Var;
                String str20 = cVar.f1219l;
                int i13 = i10;
                List<xl.g0> list3 = cVar.f1220m;
                String str21 = null;
                ArrayList arrayList2 = arrayList;
                List<am.i> list4 = cVar.f1221n;
                if (list4 != null) {
                    list = list3;
                    int size = list4.size();
                    str4 = str20;
                    if (size != 0 && size != 1) {
                        str10 = ag.x.h(((am.i) zr.z.t(list4)).f1270b, "-", ((am.i) zr.z.A(list4)).f1270b);
                    } else {
                        am.i iVar = (am.i) zr.z.v(list4);
                        if (iVar != null) {
                            str10 = iVar.f1270b;
                        } else {
                            str10 = null;
                        }
                        if (str10 == null) {
                            str10 = "";
                        }
                    }
                    str5 = str10;
                } else {
                    str4 = str20;
                    list = list3;
                    str5 = null;
                }
                boolean z11 = cVar.f1224q;
                String str22 = cVar.f1225r;
                Float f14 = cVar.f1226s;
                String str23 = cVar.f1227t;
                List<am.i> list5 = cVar.f1221n;
                if (list5 != null) {
                    str7 = str23;
                    int size2 = list5.size();
                    if (size2 != 0) {
                        str6 = str22;
                        if (size2 != 1) {
                            str9 = ag.x.h(((am.i) zr.z.t(list5)).f1270b, "-", ((am.i) zr.z.A(list5)).f1270b);
                            if (str9 != null) {
                                str8 = str9;
                                arrayList2.add(new xl.m0(str, str2, f11, z10, str3, str14, str15, str16, list2, i12, str17, f13, str18, str19, str4, list, str5, z11, str6, f14, str7, list5, str8));
                                arrayList = arrayList2;
                                i1Var = i1Var2;
                                i10 = i13;
                                it2 = it3;
                            }
                        }
                    } else {
                        str6 = str22;
                    }
                    am.i iVar2 = (am.i) zr.z.v(list5);
                    if (iVar2 != null) {
                        str21 = iVar2.f1270b;
                    }
                    if (str21 == null) {
                        str9 = "";
                    } else {
                        str9 = str21;
                    }
                    if (str9 != null) {
                    }
                } else {
                    str6 = str22;
                    str7 = str23;
                }
                str8 = "";
                arrayList2.add(new xl.m0(str, str2, f11, z10, str3, str14, str15, str16, list2, i12, str17, f13, str18, str19, str4, list, str5, z11, str6, f14, str7, list5, str8));
                arrayList = arrayList2;
                i1Var = i1Var2;
                i10 = i13;
                it2 = it3;
            }
            i1 i1Var3 = i1Var;
            i1Var3.f34587n4 = new xl.p0(i10, zr.z.O(arrayList));
            i1Var3.f34569k0.c(an.o1.f1589a);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class r<T> implements yq.e {
        public r() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            hm.g a10;
            boolean z10;
            hm.d it = (hm.d) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            i1 i1Var = i1.this;
            List<hm.g> F = i1Var.U0.F();
            if (F != null) {
                ArrayList O = zr.z.O(F);
                int i10 = it.f15997a;
                Iterator it2 = O.iterator();
                int i11 = 0;
                while (true) {
                    if (it2.hasNext()) {
                        Integer num = ((hm.g) it2.next()).f16012r;
                        if (num != null && num.intValue() == i10) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            break;
                        } else {
                            i11++;
                        }
                    } else {
                        i11 = -1;
                        break;
                    }
                }
                if (i11 >= 0) {
                    hm.g gVar = (hm.g) O.get(i11);
                    int i12 = c.f34659b[it.f15998b.ordinal()];
                    if (i12 != 1) {
                        if (i12 == 2) {
                            a10 = hm.g.a(gVar, null, 1572863);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        a10 = hm.g.a(gVar, Integer.valueOf(it.f15999c.f15995a), 1703935);
                    }
                    Intrinsics.checkNotNullParameter(O, "<this>");
                    int indexOf = O.indexOf(gVar);
                    if (indexOf != -1) {
                        O.set(indexOf, a10);
                    }
                    i1Var.U0.c(O);
                }
            }
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class r0 extends ms.j implements Function1<am.f, Unit> {
        public r0() {
            super(1);
        }

        /* JADX WARN: Removed duplicated region for block: B:38:0x0114  */
        @Override // kotlin.jvm.functions.Function1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Unit invoke(am.f fVar) {
            int i10;
            String str;
            String str2;
            String str3;
            int i11;
            float f10;
            String str4;
            List<xl.g0> list;
            String str5;
            String str6;
            String str7;
            String str8;
            String str9;
            String str10;
            am.f it = fVar;
            Intrinsics.checkNotNullParameter(it, "it");
            i1 i1Var = i1.this;
            i1Var.getClass();
            Integer num = it.f1259b;
            if (num != null) {
                i10 = num.intValue();
            } else {
                i10 = 0;
            }
            ArrayList b9 = it.b();
            ArrayList arrayList = new ArrayList(zr.q.i(b9));
            Iterator it2 = b9.iterator();
            while (it2.hasNext()) {
                am.c cVar = (am.c) it2.next();
                String str11 = cVar.f1209a;
                if (str11 == null) {
                    str = "";
                } else {
                    str = str11;
                }
                String str12 = cVar.f1212d;
                if (str12 == null) {
                    str2 = "";
                } else {
                    str2 = str12;
                }
                float f11 = cVar.f1210b;
                boolean z10 = cVar.f1211c;
                String str13 = cVar.f1213e;
                if (str13 == null) {
                    str3 = "";
                } else {
                    str3 = str13;
                }
                String str14 = cVar.f1214f;
                String str15 = cVar.f1215g;
                String str16 = cVar.h;
                List<String> list2 = cVar.f1216i;
                Iterator it3 = it2;
                Integer num2 = cVar.f1223p;
                if (num2 != null) {
                    i11 = num2.intValue();
                } else {
                    i11 = 0;
                }
                int i12 = i11;
                String str17 = cVar.f1230x;
                Float f12 = cVar.f1222o;
                if (f12 != null) {
                    f10 = f12.floatValue();
                } else {
                    f10 = 0.0f;
                }
                float f13 = f10;
                String str18 = cVar.f1217j;
                String str19 = cVar.f1218k;
                i1 i1Var2 = i1Var;
                String str20 = cVar.f1219l;
                int i13 = i10;
                List<xl.g0> list3 = cVar.f1220m;
                String str21 = null;
                ArrayList arrayList2 = arrayList;
                List<am.i> list4 = cVar.f1221n;
                if (list4 != null) {
                    list = list3;
                    int size = list4.size();
                    str4 = str20;
                    if (size != 0 && size != 1) {
                        str10 = ag.x.h(((am.i) zr.z.t(list4)).f1270b, "-", ((am.i) zr.z.A(list4)).f1270b);
                    } else {
                        am.i iVar = (am.i) zr.z.v(list4);
                        if (iVar != null) {
                            str10 = iVar.f1270b;
                        } else {
                            str10 = null;
                        }
                        if (str10 == null) {
                            str10 = "";
                        }
                    }
                    str5 = str10;
                } else {
                    str4 = str20;
                    list = list3;
                    str5 = null;
                }
                boolean z11 = cVar.f1224q;
                String str22 = cVar.f1225r;
                Float f14 = cVar.f1226s;
                String str23 = cVar.f1227t;
                List<am.i> list5 = cVar.f1221n;
                if (list5 != null) {
                    str7 = str23;
                    int size2 = list5.size();
                    if (size2 != 0) {
                        str6 = str22;
                        if (size2 != 1) {
                            str9 = ag.x.h(((am.i) zr.z.t(list5)).f1270b, "-", ((am.i) zr.z.A(list5)).f1270b);
                            if (str9 != null) {
                                str8 = str9;
                                arrayList2.add(new xl.m0(str, str2, f11, z10, str3, str14, str15, str16, list2, i12, str17, f13, str18, str19, str4, list, str5, z11, str6, f14, str7, list5, str8));
                                arrayList = arrayList2;
                                i1Var = i1Var2;
                                i10 = i13;
                                it2 = it3;
                            }
                        }
                    } else {
                        str6 = str22;
                    }
                    am.i iVar2 = (am.i) zr.z.v(list5);
                    if (iVar2 != null) {
                        str21 = iVar2.f1270b;
                    }
                    if (str21 == null) {
                        str9 = "";
                    } else {
                        str9 = str21;
                    }
                    if (str9 != null) {
                    }
                } else {
                    str6 = str22;
                    str7 = str23;
                }
                str8 = "";
                arrayList2.add(new xl.m0(str, str2, f11, z10, str3, str14, str15, str16, list2, i12, str17, f13, str18, str19, str4, list, str5, z11, str6, f14, str7, list5, str8));
                arrayList = arrayList2;
                i1Var = i1Var2;
                i10 = i13;
                it2 = it3;
            }
            i1 i1Var3 = i1Var;
            i1Var3.f34592o4 = new xl.c0(i10, zr.z.O(arrayList));
            i1Var3.f34574l0.c(an.o1.f1589a);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class s extends ms.j implements Function1<an.o1, Unit> {
        public s() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            String str6;
            String str7;
            String str8;
            double d5;
            String str9;
            String str10;
            String str11;
            xl.s0 s0Var;
            xl.w0 w0Var;
            i1 i1Var = i1.this;
            xl.e0 e0Var = i1Var.f34565j1.f15070b;
            String str12 = null;
            if (e0Var != null) {
                str = e0Var.f35858b;
            } else {
                str = null;
            }
            xl.y0 W0 = i1Var.W0();
            if (W0 != null && (w0Var = W0.h) != null) {
                str2 = w0Var.f36160a;
            } else {
                str2 = null;
            }
            xl.y0 W02 = i1Var.W0();
            if (W02 != null && (s0Var = W02.f36208j) != null) {
                str3 = s0Var.f36071a;
            } else {
                str3 = null;
            }
            xl.y yVar = i1Var.f34605r3;
            if (yVar != null) {
                str4 = yVar.f36174b;
            } else {
                str4 = null;
            }
            if (str4 != null && str != null) {
                boolean y02 = i1Var.L.y0();
                h1.n nVar = i1Var.f34590o2;
                xq.a aVar = i1Var.f29715i;
                h1.o<String> oVar = i1Var.J1;
                String str13 = "";
                if (y02) {
                    if (nVar.f15069b) {
                        String str14 = i1Var.f34557h3;
                        if (str14 != null) {
                            i1Var.f34596p3.c(str14);
                        } else {
                            Intrinsics.k("productId");
                            throw null;
                        }
                    } else {
                        wl.b0 b0Var = i1Var.f34636y;
                        String str15 = i1Var.f34557h3;
                        if (str15 != null) {
                            String str16 = oVar.f15070b;
                            if (str16 == null) {
                                str16 = "";
                            }
                            xl.y yVar2 = i1Var.f34605r3;
                            if (yVar2 != null) {
                                str10 = yVar2.f36174b;
                            } else {
                                str10 = null;
                            }
                            Intrinsics.c(str10);
                            xl.y0 W03 = i1Var.W0();
                            if (W03 != null) {
                                str11 = W03.f36202c;
                            } else {
                                str11 = null;
                            }
                            or.a.a(or.c.j(b0Var.F(str15, str16, str10, str, str2, str3, str11), null, new c2(i1Var, str), 1), aVar);
                            hj.d dVar = i1Var.K;
                            String str17 = i1Var.f34557h3;
                            if (str17 != null) {
                                d.a.a(dVar, "APPPRODUCT", "wishlist_op", str17, null, 8);
                            } else {
                                Intrinsics.k("productId");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("productId");
                            throw null;
                        }
                    }
                } else if (nVar.f15069b) {
                    wl.b0 b0Var2 = i1Var.f34636y;
                    xl.y yVar3 = i1Var.f34605r3;
                    if (yVar3 != null) {
                        str7 = yVar3.f36174b;
                    } else {
                        str7 = null;
                    }
                    Intrinsics.c(str7);
                    xl.y0 W04 = i1Var.W0();
                    if (W04 != null) {
                        str8 = W04.f36202c;
                    } else {
                        str8 = null;
                    }
                    or.a.a(or.c.j(b0Var2.G(str7, str, null, null, str8), null, new d2(i1Var, str), 1), aVar);
                } else {
                    wl.b0 b0Var3 = i1Var.f34636y;
                    String str18 = i1Var.f34557h3;
                    if (str18 != null) {
                        String str19 = oVar.f15070b;
                        if (str19 == null) {
                            str19 = "";
                        }
                        xl.y yVar4 = i1Var.f34605r3;
                        if (yVar4 != null) {
                            str5 = yVar4.f36174b;
                        } else {
                            str5 = null;
                        }
                        Intrinsics.c(str5);
                        xl.y0 W05 = i1Var.W0();
                        if (W05 != null) {
                            str6 = W05.f36202c;
                        } else {
                            str6 = null;
                        }
                        or.a.a(or.c.j(b0Var3.F(str18, str19, str5, str, null, null, str6), null, new e2(i1Var, str), 1), aVar);
                    } else {
                        Intrinsics.k("productId");
                        throw null;
                    }
                }
                String str20 = i1Var.D3;
                if (str20 != null) {
                    xl.y0 W06 = i1Var.W0();
                    if (W06 != null) {
                        d5 = W06.f36205f;
                    } else {
                        d5 = 0.0d;
                    }
                    if (i1Var.f34606r4) {
                        str9 = "scan_product";
                    } else {
                        str9 = "product_detail";
                    }
                    String str21 = str9;
                    hj.j jVar = i1Var.I;
                    String str22 = oVar.f15070b;
                    if (str22 == null) {
                        str22 = "";
                    }
                    Double valueOf = Double.valueOf(d5);
                    Double valueOf2 = Double.valueOf(d5);
                    String str23 = i1Var.f34557h3;
                    if (str23 != null) {
                        xl.y yVar5 = i1Var.f34605r3;
                        if (yVar5 != null) {
                            str12 = yVar5.f36174b;
                        }
                        if (str12 != null) {
                            str13 = str12;
                        }
                        jVar.n(str20, str22, valueOf, valueOf2, null, str21, str23, str13);
                    } else {
                        Intrinsics.k("productId");
                        throw null;
                    }
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class s0<T, R> implements yq.j {
        public s0() {
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            an.o1 it = (an.o1) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            return i1.this.f34636y.C().k(new xl.b("", 0, "", 0.0f, 0.0f, false, 0.0f));
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class t extends ms.j implements Function1<am.f, Unit> {
        public t() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(am.f fVar) {
            am.f it = fVar;
            Intrinsics.checkNotNullParameter(it, "it");
            i1 i1Var = i1.this;
            xl.v0 a22 = i1Var.a2(it);
            i1Var.K3 = a22;
            i1Var.L3.c(a22);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class t0 extends ms.j implements Function1<xl.b1, Unit> {
        public t0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(xl.b1 b1Var) {
            String str;
            xl.b1 it = b1Var;
            Intrinsics.checkNotNullParameter(it, "it");
            i1 i1Var = i1.this;
            tr.a<Pair<xl.d1, xl.d1>> aVar = i1Var.f34609s2;
            xl.d1 d1Var = it.f35835a;
            xl.d1 a10 = xl.d1.a(d1Var, zr.z.I(d1Var.f35852c, 20));
            xl.d1 d1Var2 = it.f35836b;
            aVar.c(new Pair<>(a10, xl.d1.a(d1Var2, zr.z.I(d1Var2.f35852c, 20))));
            xl.d1 d1Var3 = it.f35835a;
            String str2 = null;
            if (!d1Var3.f35852c.isEmpty()) {
                hj.a.b(i1Var.H, "Styling", "Display", "StylingBook", d1Var3.f35852c.size(), i1Var.D3, null, null, null, null, null, null, null, null, null, 130992);
                hj.j jVar = i1Var.I;
                xl.y yVar = i1Var.f34605r3;
                if (yVar != null) {
                    str = yVar.f36174b;
                } else {
                    str = null;
                }
                hj.j.t(jVar, "styling", "display_styling", null, null, null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048540);
            }
            List<xl.c1> list = d1Var2.f35852c;
            if (!list.isEmpty()) {
                hj.a.b(i1Var.H, "Styling", "Display", "StyleHint", list.size(), i1Var.D3, null, null, null, null, null, null, null, null, null, 130992);
                hj.j jVar2 = i1Var.I;
                xl.y yVar2 = i1Var.f34605r3;
                if (yVar2 != null) {
                    str2 = yVar2.f36174b;
                }
                hj.j.t(jVar2, "stylehint", "display_styling", null, null, null, str2, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048540);
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class u extends ms.j implements Function1<am.f, Unit> {
        public u() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(am.f fVar) {
            am.f it = fVar;
            Intrinsics.checkNotNullParameter(it, "it");
            i1 i1Var = i1.this;
            xl.v0 a22 = i1Var.a2(it);
            a22.f36156d = Boolean.TRUE;
            i1Var.M3.c(a22);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class u0 extends ms.j implements Function1<xl.b, Unit> {
        public u0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(xl.b bVar) {
            xl.b it = bVar;
            Intrinsics.checkNotNullParameter(it, "it");
            i1 i1Var = i1.this;
            Integer num = i1Var.f34553g3.f15070b;
            boolean z10 = true;
            if (num == null) {
                num = 1;
            }
            hj.a.b(i1Var.H, "Products", "AddToCart", null, num.intValue(), i1Var.D3, null, null, null, null, null, null, null, null, null, 130996);
            i1Var.W2.s(true);
            if (!it.f35811f && !lj.g.b(i1Var.V1)) {
                z10 = false;
            }
            String basketId = it.f35806a;
            int i10 = it.f35807b;
            String currency = it.f35808c;
            float f10 = it.f35809d;
            float f11 = it.f35810e;
            float f12 = it.f35812g;
            Intrinsics.checkNotNullParameter(basketId, "basketId");
            Intrinsics.checkNotNullParameter(currency, "currency");
            i1Var.f34532c0.c(new xl.b(basketId, i10, currency, f10, f11, z10, f12));
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class v extends ms.j implements Function1<Boolean, Unit> {
        public v() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            Boolean neverShowAgain = bool;
            Intrinsics.checkNotNullParameter(neverShowAgain, "neverShowAgain");
            i1.this.G2 = neverShowAgain.booleanValue();
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class v0 extends ms.j implements Function1<an.o1, Unit> {
        public v0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            an.o1 it = o1Var;
            Intrinsics.checkNotNullParameter(it, "it");
            i1.this.Z0.c(an.o1.f1589a);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class w extends ms.j implements Function1<cm.a, Unit> {
        public w() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(cm.a aVar) {
            cm.a it = aVar;
            Intrinsics.checkNotNullParameter(it, "it");
            i1.this.B1.s(it);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class w0 extends ms.j implements Function1<an.o1, Unit> {
        public w0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            an.o1 it = o1Var;
            Intrinsics.checkNotNullParameter(it, "it");
            i1.this.V.c(new h3());
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class x extends ms.j implements Function1<Boolean, Unit> {
        public x() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            Boolean showTooltip = bool;
            Intrinsics.checkNotNullParameter(showTooltip, "showTooltip");
            i1.this.f34568j4.s(showTooltip.booleanValue());
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class x0<T> implements yq.e {
        public x0() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // yq.e
        public final void accept(Object obj) {
            Pair pair = (Pair) obj;
            Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
            String str = (String) pair.f21784a;
            boolean booleanValue = ((Boolean) pair.f21785b).booleanValue();
            i1 i1Var = i1.this;
            i1Var.D2.s(str);
            i1Var.C2.s(booleanValue);
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class y extends ms.j implements Function1<Boolean, Unit> {
        public y() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            Boolean showTooltip = bool;
            Intrinsics.checkNotNullParameter(showTooltip, "showTooltip");
            i1.this.f34573k4 = showTooltip.booleanValue();
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class y0 extends ms.j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final y0 f34707a = new y0();

        public y0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Throwable it = th2;
            Intrinsics.checkNotNullParameter(it, "it");
            vt.a.f33658a.d(it, a0.a.k("error: ", it.getMessage()), new Object[0]);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class z extends ms.j implements Function1<xl.z0, Unit> {
        public z() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(xl.z0 z0Var) {
            String str;
            xl.z0 it = z0Var;
            Intrinsics.checkNotNullParameter(it, "it");
            i1 i1Var = i1.this;
            i1Var.f34600q2.c(zr.z.I(it.f36225a, 20));
            List<xl.k> list = it.f36225a;
            if (!list.isEmpty()) {
                hj.a.b(i1Var.H, "Styling", "Display", "StylingBook", list.size(), i1Var.D3, null, null, null, null, null, null, null, null, null, 130992);
                hj.j jVar = i1Var.I;
                xl.y yVar = i1Var.f34605r3;
                if (yVar != null) {
                    str = yVar.f36174b;
                } else {
                    str = null;
                }
                hj.j.t(jVar, "styling", "display_styling", null, null, null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048540);
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class z0 extends ms.j implements Function1<Pair<? extends List<? extends xl.m1>, ? extends gk.l>, Unit> {

        /* compiled from: ProductViewModel.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f34710a;

            /* renamed from: b, reason: collision with root package name */
            public static final /* synthetic */ int[] f34711b;

            static {
                int[] iArr = new int[gk.x.values().length];
                try {
                    iArr[gk.x.OUT_OF_STOCK.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[gk.x.LOW_STOCK.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[gk.x.IN_STOCK.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[gk.x.NG_PRODUCT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[gk.x.NOT_CARRIED.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[gk.x.ONLINE_LIMITED.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[gk.x.NOT_AVAILABLE.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[gk.x.UNKNOWN.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[gk.x.NG_STORE.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[gk.x.EMPTY.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                f34710a = iArr;
                int[] iArr2 = new int[gk.l.values().length];
                try {
                    iArr2[gk.l.NEAREST.ordinal()] = 1;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr2[gk.l.RECOMMEND.ordinal()] = 2;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr2[gk.l.UNKNOWN.ordinal()] = 3;
                } catch (NoSuchFieldError unused13) {
                }
                f34711b = iArr2;
            }
        }

        public z0() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:116:0x0193  */
        /* JADX WARN: Removed duplicated region for block: B:119:0x0196 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:133:0x0129 A[LOOP:3: B:123:0x00eb->B:133:0x0129, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:134:0x0127 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:21:0x01dd  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x01ef  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x01f9  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0209  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0223  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0235  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x026d  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x0287  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x0210  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x01fb  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x01e0  */
        @Override // kotlin.jvm.functions.Function1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Unit invoke(Pair<? extends List<? extends xl.m1>, ? extends gk.l> pair) {
            Object obj;
            gk.x xVar;
            gk.x xVar2;
            gk.x xVar3;
            gk.x xVar4;
            boolean z10;
            Iterator it;
            boolean z11;
            boolean z12;
            int i10;
            xl.y0 W0;
            boolean z13;
            Integer num;
            boolean z14;
            xl.v vVar;
            Integer num2;
            boolean z15;
            gk.x xVar5;
            boolean z16;
            boolean z17;
            Pair<? extends List<? extends xl.m1>, ? extends gk.l> pair2 = pair;
            Intrinsics.checkNotNullParameter(pair2, "<name for destructuring parameter 0>");
            List list = (List) pair2.f21784a;
            gk.l lVar = (gk.l) pair2.f21785b;
            i1 i1Var = i1.this;
            i1Var.f34618u2.clear();
            h1.l<xl.m1> lVar2 = i1Var.f34623v2;
            lVar2.clear();
            List list2 = list;
            Iterator it2 = list2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    obj = it2.next();
                    if (((xl.m1) obj).f36007f != gk.x.NG_STORE) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    if (z17) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            xl.m1 m1Var = (xl.m1) obj;
            if (m1Var != null) {
                xVar = m1Var.f36007f;
            } else {
                xVar = null;
            }
            gk.x xVar6 = gk.x.NG_PRODUCT;
            h1.n nVar = i1Var.f34613t2;
            h1.n nVar2 = i1Var.T2;
            an.a0 a0Var = i1Var.L;
            h1.l<xl.m1> lVar3 = i1Var.f34618u2;
            h1.o<Integer> oVar = i1Var.F2;
            if (xVar == xVar6 && i1Var.c0()) {
                oVar.s(Integer.valueOf(R.string.text_store_inventory_purhcase_unavailable_ng_product));
                nVar2.s(false);
            } else {
                if (m1Var != null) {
                    xVar2 = m1Var.f36007f;
                } else {
                    xVar2 = null;
                }
                if (xVar2 == gk.x.NOT_CARRIED && i1Var.c0()) {
                    oVar.s(Integer.valueOf(R.string.text_store_inventory_purhcase_unavailable_unreleased_product));
                    nVar2.s(false);
                } else {
                    if (m1Var != null) {
                        xVar3 = m1Var.f36007f;
                    } else {
                        xVar3 = null;
                    }
                    if (xVar3 == gk.x.NOT_AVAILABLE && i1Var.c0()) {
                        oVar.s(Integer.valueOf(R.string.text_store_inventory_purhcase_unavailable_online_only_product));
                        nVar2.s(false);
                    } else {
                        if (m1Var != null) {
                            xVar4 = m1Var.f36007f;
                        } else {
                            xVar4 = null;
                        }
                        if (xVar4 == gk.x.TEMPORARY_DATA && a0Var.a0()) {
                            oVar.s(Integer.valueOf(R.string.text_store_inventory_purhcase_unavailable_ng_product));
                            nVar2.s(false);
                        } else {
                            ArrayList arrayList = new ArrayList();
                            Iterator it3 = list2.iterator();
                            while (it3.hasNext()) {
                                xl.m1 m1Var2 = (xl.m1) it3.next();
                                h1.l lVar4 = i1Var.f34576l2;
                                if (!(lVar4 instanceof Collection) || !lVar4.isEmpty()) {
                                    Iterator<T> it4 = lVar4.iterator();
                                    while (it4.hasNext()) {
                                        xl.g0 g0Var = (xl.g0) it4.next();
                                        it = it3;
                                        if (!Intrinsics.a(g0Var.f35883b, wl.a0.COMING_SOON.getValue())) {
                                            String value = wl.a0.PRE_SALES.getValue();
                                            String str = g0Var.f35883b;
                                            if (!Intrinsics.a(str, value) && !Intrinsics.a(str, wl.a0.ONLINE_ONLY.getValue())) {
                                                z11 = false;
                                                if (!z11) {
                                                    z12 = true;
                                                    if (z12 && i1Var.F3) {
                                                        gk.x xVar7 = m1Var2.f36007f;
                                                        if (xVar7 == null) {
                                                            i10 = -1;
                                                        } else {
                                                            i10 = a.f34710a[xVar7.ordinal()];
                                                        }
                                                        switch (i10) {
                                                            case 1:
                                                            case 2:
                                                            case 3:
                                                            case 4:
                                                            case 5:
                                                            case 6:
                                                            case 7:
                                                                break;
                                                            case 8:
                                                                m1Var2 = xl.m1.a(m1Var2, i1Var.J.getString(R.string.text_storesearch_bynearest), null, null, null, null, 509);
                                                                break;
                                                            case 9:
                                                            case 10:
                                                                m1Var2 = null;
                                                                break;
                                                            default:
                                                                m1Var2 = xl.m1.a(m1Var2, null, null, Integer.valueOf(R.drawable.ic_storeinventory_unavailable), null, null, 499);
                                                                break;
                                                        }
                                                    } else {
                                                        gk.x xVar8 = gk.x.NG_PRODUCT;
                                                        m1Var2 = xl.m1.a(m1Var2, null, xVar8.getStockTextResId(), xVar8.getStockImageResId(), null, null, 499);
                                                    }
                                                    if (m1Var2 == null) {
                                                        arrayList.add(m1Var2);
                                                    }
                                                    it3 = it;
                                                } else {
                                                    it3 = it;
                                                }
                                            }
                                        }
                                        z11 = true;
                                        if (!z11) {
                                        }
                                    }
                                }
                                it = it3;
                                z12 = false;
                                if (z12) {
                                }
                                gk.x xVar82 = gk.x.NG_PRODUCT;
                                m1Var2 = xl.m1.a(m1Var2, null, xVar82.getStockTextResId(), xVar82.getStockImageResId(), null, null, 499);
                                if (m1Var2 == null) {
                                }
                                it3 = it;
                            }
                            if (i1Var.c0() && arrayList.isEmpty()) {
                                boolean z18 = nVar.f15069b;
                                if (z18) {
                                    oVar.s(Integer.valueOf(R.string.text_no_store_available_for_recommendation_message_01));
                                } else if (!z18) {
                                    oVar.s(Integer.valueOf(R.string.text_find_in_store_unavailable_product_description01));
                                }
                                z10 = false;
                            } else {
                                z10 = false;
                                oVar.s(0);
                                nVar2.s(true);
                                lVar3.addAll(arrayList);
                                lVar2.addAll(arrayList);
                            }
                            W0 = i1Var.W0();
                            if (W0 == null) {
                                z13 = W0.f36223z;
                            } else {
                                z13 = z10;
                            }
                            nVar.s(z13);
                            h1.n nVar3 = i1Var.A2;
                            num = i1Var.f34553g3.f15070b;
                            if (num == null) {
                                num = 1;
                            }
                            if (num.intValue() <= 1) {
                                z14 = true;
                            } else {
                                z14 = z10;
                            }
                            nVar3.s(z14);
                            h1.n nVar4 = i1Var.B2;
                            vVar = i1Var.f34632x1.f15070b;
                            if (vVar == null) {
                                num2 = Integer.valueOf(vVar.f36147a);
                            } else {
                                num2 = null;
                            }
                            if (num2 == null && num2.intValue() != 0) {
                                z15 = true;
                            } else {
                                z15 = z10;
                            }
                            nVar4.s(z15);
                            if (lVar == gk.l.NEAREST) {
                                i1Var.H2.s(lVar);
                            }
                            i1Var.I2.c(an.o1.f1589a);
                            if (a0Var.a0()) {
                                if (m1Var != null) {
                                    xVar5 = m1Var.f36007f;
                                } else {
                                    xVar5 = null;
                                }
                                if (xVar5 != gk.x.TEMPORARY_DATA) {
                                    if (!(lVar3 instanceof Collection) || !lVar3.isEmpty()) {
                                        Iterator it5 = lVar3.iterator();
                                        while (it5.hasNext()) {
                                            if (Intrinsics.a(((xl.m1) it5.next()).f36008g, Boolean.TRUE)) {
                                                z16 = z10;
                                                tr.a<Boolean> aVar = i1Var.f34645z2;
                                                tr.b<yr.l<String, String, Integer>> bVar = i1Var.f34544e3;
                                                if (!z16) {
                                                    aVar.c(Boolean.FALSE);
                                                    bVar.c(new yr.l<>("unsupported", i1Var.D3, Integer.valueOf(lVar3.size())));
                                                } else {
                                                    aVar.c(Boolean.TRUE);
                                                    int i11 = a.f34711b[lVar.ordinal()];
                                                    if (i11 != 1) {
                                                        if (i11 == 2) {
                                                            bVar.c(new yr.l<>("recommend", i1Var.D3, Integer.valueOf(lVar3.size())));
                                                        }
                                                    } else {
                                                        bVar.c(new yr.l<>("geo", i1Var.D3, Integer.valueOf(lVar3.size())));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    z16 = true;
                                    tr.a<Boolean> aVar2 = i1Var.f34645z2;
                                    tr.b<yr.l<String, String, Integer>> bVar2 = i1Var.f34544e3;
                                    if (!z16) {
                                    }
                                }
                            }
                            return Unit.f21786a;
                        }
                    }
                }
            }
            z10 = false;
            W0 = i1Var.W0();
            if (W0 == null) {
            }
            nVar.s(z13);
            h1.n nVar32 = i1Var.A2;
            num = i1Var.f34553g3.f15070b;
            if (num == null) {
            }
            if (num.intValue() <= 1) {
            }
            nVar32.s(z14);
            h1.n nVar42 = i1Var.B2;
            vVar = i1Var.f34632x1.f15070b;
            if (vVar == null) {
            }
            if (num2 == null) {
            }
            z15 = z10;
            nVar42.s(z15);
            if (lVar == gk.l.NEAREST) {
            }
            i1Var.I2.c(an.o1.f1589a);
            if (a0Var.a0()) {
            }
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(@NotNull Application application, @NotNull wl.b0 useCase, @NotNull bm.b productMaterialUseCase, @NotNull k2 storeInfoBannerUseCase, @NotNull com.uniqlo.ja.catalogue.screen.storelist.a storeListUseCase, @NotNull il.a membershipUseCase, @NotNull mk.c favoriteListUseCase, @NotNull um.a storeSelectionUseCase, @NotNull jk.e couponListUseCase, @NotNull wl.f bodygramMySizeAssistUseCase, @NotNull hj.a analyticsManager, @NotNull hj.j firebaseAnalyticsManager, @NotNull gk.t resourceProvider, @NotNull hj.d certonaDataCollectionManager, @NotNull an.a0 featureFlagsConfiguration, @NotNull an.f2 urls, @NotNull vk.b iqUseCase, @NotNull k7.b endpoint, @NotNull w7.b apiParams, @NotNull q8.a accountPreferences, @NotNull wq.o observeOnScheduler, @NotNull wq.o subscribeOnScheduler) {
        super(useCase, iqUseCase);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(productMaterialUseCase, "productMaterialUseCase");
        Intrinsics.checkNotNullParameter(storeInfoBannerUseCase, "storeInfoBannerUseCase");
        Intrinsics.checkNotNullParameter(storeListUseCase, "storeListUseCase");
        Intrinsics.checkNotNullParameter(membershipUseCase, "membershipUseCase");
        Intrinsics.checkNotNullParameter(favoriteListUseCase, "favoriteListUseCase");
        Intrinsics.checkNotNullParameter(storeSelectionUseCase, "storeSelectionUseCase");
        Intrinsics.checkNotNullParameter(couponListUseCase, "couponListUseCase");
        Intrinsics.checkNotNullParameter(bodygramMySizeAssistUseCase, "bodygramMySizeAssistUseCase");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(certonaDataCollectionManager, "certonaDataCollectionManager");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(urls, "urls");
        Intrinsics.checkNotNullParameter(iqUseCase, "iqUseCase");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(apiParams, "apiParams");
        Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        this.f34630x = application;
        this.f34636y = useCase;
        this.f34642z = productMaterialUseCase;
        this.A = storeInfoBannerUseCase;
        this.B = storeListUseCase;
        this.C = membershipUseCase;
        this.D = favoriteListUseCase;
        this.E = storeSelectionUseCase;
        this.F = couponListUseCase;
        this.G = bodygramMySizeAssistUseCase;
        this.H = analyticsManager;
        this.I = firebaseAnalyticsManager;
        this.J = resourceProvider;
        this.K = certonaDataCollectionManager;
        this.L = featureFlagsConfiguration;
        this.M = urls;
        this.N = iqUseCase;
        this.O = endpoint;
        this.P = apiParams;
        this.Q = accountPreferences;
        this.R = observeOnScheduler;
        this.S = subscribeOnScheduler;
        this.V = androidx.activity.b.l("create(...)");
        this.W = androidx.activity.b.l("create(...)");
        this.X = androidx.activity.b.l("create(...)");
        this.Y = androidx.activity.b.l("create(...)");
        this.Z = androidx.activity.b.l("create(...)");
        this.f34522a0 = androidx.activity.b.l("create(...)");
        this.f34527b0 = androidx.activity.b.l("create(...)");
        this.f34532c0 = androidx.activity.b.l("create(...)");
        this.f34537d0 = androidx.activity.b.l("create(...)");
        this.e0 = androidx.activity.b.l("create(...)");
        this.f34546f0 = androidx.activity.b.l("create(...)");
        this.g0 = androidx.activity.b.l("create(...)");
        this.f34554h0 = androidx.activity.b.l("create(...)");
        this.f34559i0 = androidx.activity.b.l("create(...)");
        this.f34564j0 = androidx.activity.b.l("create(...)");
        this.f34569k0 = androidx.activity.b.l("create(...)");
        this.f34574l0 = androidx.activity.b.l("create(...)");
        this.f34579m0 = androidx.activity.b.l("create(...)");
        this.f34583n0 = androidx.activity.b.l("create(...)");
        this.f34588o0 = androidx.activity.b.l("create(...)");
        this.f34593p0 = androidx.activity.b.l("create(...)");
        this.f34598q0 = androidx.activity.b.l("create(...)");
        this.f34603r0 = androidx.activity.b.l("create(...)");
        this.f34607s0 = androidx.activity.b.l("create(...)");
        this.f34612t0 = androidx.activity.b.l("create(...)");
        this.f34616u0 = androidx.activity.b.l("create(...)");
        this.f34621v0 = androidx.activity.b.l("create(...)");
        this.f34625w0 = androidx.activity.b.l("create(...)");
        this.f34631x0 = androidx.activity.b.l("create(...)");
        this.f34637y0 = androidx.activity.b.l("create(...)");
        this.f34643z0 = vm.a.a(featureFlagsConfiguration.E() ? gk.m.CM : gk.m.INCH, null);
        this.A0 = androidx.activity.b.l("create(...)");
        this.B0 = androidx.activity.b.l("create(...)");
        this.C0 = androidx.activity.b.l("create(...)");
        this.D0 = androidx.activity.b.l("create(...)");
        this.E0 = androidx.activity.b.l("create(...)");
        this.F0 = androidx.activity.b.l("create(...)");
        this.G0 = androidx.activity.b.l("create(...)");
        this.H0 = androidx.activity.b.l("create(...)");
        this.I0 = androidx.activity.b.l("create(...)");
        this.J0 = androidx.activity.b.l("create(...)");
        this.K0 = androidx.activity.b.l("create(...)");
        this.L0 = androidx.activity.b.l("create(...)");
        this.M0 = androidx.activity.b.l("create(...)");
        featureFlagsConfiguration.I0();
        this.N0 = false;
        this.O0 = androidx.activity.b.l("create(...)");
        this.P0 = androidx.activity.b.l("create(...)");
        this.Q0 = androidx.activity.b.l("create(...)");
        this.R0 = androidx.activity.b.l("create(...)");
        this.S0 = androidx.activity.b.l("create(...)");
        this.T0 = new h1.n(false);
        tr.a<List<hm.g>> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.U0 = D;
        this.V0 = new h1.q(0);
        this.W0 = new h1.o<>();
        this.X0 = new h1.n(false);
        this.Y0 = new h1.n(false);
        this.Z0 = androidx.activity.b.l("create(...)");
        hr.a0 O3 = storeListUseCase.O3();
        d dVar = new d();
        O3.getClass();
        hr.f0 f0Var = new hr.f0(O3, dVar);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        this.f34523a1 = f0Var;
        tr.a<List<xl.e0>> D2 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D2, "create(...)");
        this.f34528b1 = D2;
        tr.a<List<xl.x0>> D3 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D3, "create(...)");
        this.f34533c1 = D3;
        tr.a<List<xl.t0>> D4 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D4, "create(...)");
        this.f34538d1 = D4;
        this.f34542e1 = new ArrayList();
        this.f34547f1 = new ArrayList();
        this.f34551g1 = new ArrayList();
        this.f34555h1 = new h1.o<>();
        this.f34560i1 = new h1.o<>();
        this.f34565j1 = new h1.o<>();
        this.f34570k1 = new h1.o<>();
        this.f34575l1 = new h1.o<>();
        this.f34608s1 = new h1.l();
        this.t1 = new h1.l();
        this.f34626w1 = new h1.o<>();
        this.f34632x1 = new h1.o<>();
        this.f34638y1 = new h1.o<>();
        this.f34644z1 = new h1.o<>();
        this.A1 = new h1.o<>(Float.valueOf(0.0f));
        this.B1 = new h1.o<>();
        this.C1 = new h1.p(0.0f);
        this.D1 = new h1.o<>("");
        this.E1 = new h1.n();
        this.F1 = new h1.o<>("");
        this.G1 = new h1.n();
        this.H1 = new h1.p(0.0f);
        this.I1 = new h1.o<>("");
        this.J1 = new h1.o<>("");
        this.K1 = new h1.o<>("");
        this.L1 = new h1.o<>("");
        this.M1 = new h1.o<>("");
        this.N1 = new h1.p(0.0f);
        this.O1 = new h1.o<>("-");
        this.P1 = new h1.q(-1);
        this.Q1 = new h1.o<>("");
        this.R1 = new h1.o<>("");
        this.S1 = new h1.o<>("");
        this.T1 = new h1.n();
        this.U1 = new h1.n();
        this.V1 = new h1.n();
        this.W1 = new h1.n();
        this.X1 = new h1.n();
        this.Y1 = new h1.n(false);
        this.Z1 = new h1.n(false);
        this.f34524a2 = new h1.n();
        this.f34529b2 = new h1.n();
        this.f34534c2 = new h1.n(false);
        tr.a<List<xl.j1>> D5 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D5, "create(...)");
        this.f34539d2 = D5;
        this.f34543e2 = new h1.o<>();
        this.f34552g2 = new h1.o<>();
        this.f34561i2 = featureFlagsConfiguration.g0();
        this.f34566j2 = new ArrayList();
        this.f34571k2 = new h1.l();
        this.f34576l2 = new h1.l();
        this.f34581m2 = new h1.l();
        this.f34585n2 = new h1.o<>();
        this.f34590o2 = new h1.n(false);
        this.f34595p2 = new h1.o<>("");
        tr.a<List<xl.k>> D6 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D6, "create(...)");
        this.f34600q2 = D6;
        tr.a<List<xl.r1>> D7 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D7, "create(...)");
        this.f34604r2 = D7;
        tr.a<Pair<xl.d1, xl.d1>> D8 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D8, "create(...)");
        this.f34609s2 = D8;
        this.f34613t2 = new h1.n(false);
        this.f34618u2 = new h1.l<>();
        this.f34623v2 = new h1.l<>();
        this.f34627w2 = new h1.n(false);
        this.f34633x2 = new h1.n(false);
        new h1.q(R.string.text_search_store_inventory_in_other_store);
        tr.a<Boolean> D9 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D9, "create(...)");
        this.f34639y2 = D9;
        tr.a<Boolean> D10 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D10, "create(...)");
        this.f34645z2 = D10;
        this.A2 = new h1.n(false);
        this.B2 = new h1.n(false);
        this.C2 = new h1.n(false);
        this.D2 = new h1.o<>("");
        this.E2 = new h1.n(false);
        this.F2 = new h1.o<>(0);
        this.H2 = new h1.o<>(gk.l.UNKNOWN);
        this.I2 = androidx.activity.b.l("create(...)");
        this.J2 = androidx.activity.b.l("create(...)");
        this.K2 = androidx.activity.b.l("create(...)");
        this.L2 = androidx.activity.b.l("create(...)");
        this.N2 = new h1.n(false);
        this.O2 = androidx.activity.b.l("create(...)");
        this.P2 = androidx.activity.b.l("create(...)");
        this.Q2 = androidx.activity.b.l("create(...)");
        this.R2 = new h1.n(false);
        this.S2 = new h1.n(false);
        this.T2 = new h1.n(true);
        this.U2 = new h1.n(false);
        this.V2 = new h1.n(false);
        this.W2 = new h1.n(false);
        this.X2 = new h1.n(false);
        this.Y2 = new h1.n(false);
        this.Z2 = new h1.n(false);
        this.f34525a3 = new h1.n(false);
        this.f34530b3 = new h1.n(false);
        this.f34535c3 = new h1.n(false);
        this.f34544e3 = androidx.activity.b.l("create(...)");
        this.f34553g3 = new h1.o<>(1);
        this.f34586n3 = new h1.o<>(Integer.valueOf(R.string.text_size));
        this.f34591o3 = androidx.activity.b.l("create(...)");
        this.f34596p3 = androidx.activity.b.l("create(...)");
        this.f34601q3 = androidx.activity.b.l("create(...)");
        this.f34610s3 = androidx.activity.b.l("create(...)");
        this.f34614t3 = androidx.activity.b.l("create(...)");
        this.f34634x3 = 1800000L;
        this.f34640y3 = androidx.activity.b.l("create(...)");
        this.f34646z3 = new h1.n(false);
        this.A3 = androidx.activity.b.l("create(...)");
        this.D3 = "";
        this.E3 = "";
        this.F3 = true;
        this.G3 = new h1.n(true);
        this.H3 = new h1.n(true);
        this.I3 = new h1.n(false);
        this.L3 = androidx.activity.b.l("create(...)");
        this.M3 = androidx.activity.b.l("create(...)");
        this.Q3 = "";
        this.R3 = "";
        this.S3 = androidx.activity.b.l("create(...)");
        this.T3 = androidx.activity.b.l("create(...)");
        this.U3 = androidx.activity.b.l("create(...)");
        this.V3 = androidx.activity.b.l("create(...)");
        this.W3 = androidx.activity.b.l("create(...)");
        this.X3 = androidx.activity.b.l("create(...)");
        this.Y3 = androidx.activity.b.l("create(...)");
        this.Z3 = new an.x0<>(new j());
        this.f34526a4 = new h1.n(false);
        this.f34531b4 = new h1.n(false);
        this.f34536c4 = new h1.n(true);
        this.f34541d4 = new h1.n(false);
        new h1.n(false);
        this.f34545e4 = new h1.o<>();
        this.f34550f4 = new h1.n(false);
        this.g4 = new h1.n(false);
        this.f34558h4 = new h1.n(false);
        this.f34563i4 = new h1.n(false);
        this.f34568j4 = new h1.n(false);
        this.f34578l4 = new h1.n(false);
        this.f34597p4 = new ArrayList();
        this.f34611s4 = new an.x0<>(new h());
        this.f34615t4 = new an.y0<>(new g());
        this.f34620u4 = new h1.n(false);
        this.v4 = new h1.l();
        this.f34629w4 = androidx.activity.b.l("create(...)");
        this.f34641y4 = new xq.a();
        this.f34647z4 = new h1.o<>();
        this.A4 = new h1.o<>();
        this.B4 = new h1.o<>();
        this.C4 = new LinkedHashMap();
        Boolean bool = Boolean.FALSE;
        this.D4 = new h1.o<>(bool);
        this.E4 = new h1.o<>(bool);
        this.F4 = new h1.o<>("");
        this.G4 = androidx.activity.b.l("create(...)");
        this.M4 = new ArrayList<>();
        this.N4 = androidx.activity.b.l("create(...)");
        this.O4 = new l();
        this.P4 = new h1.n(false);
        this.R4 = androidx.activity.b.l("create(...)");
        this.S4 = d0.c.f34074a;
    }

    public static final void G(i1 i1Var) {
        hj.j.t(i1Var.I, "my_size_assist", "display_my_size_assist", i1Var.R1.f15070b, null, null, null, null, null, null, null, Integer.valueOf(i1Var.f34541d4.f15069b ? 1 : 0), null, null, null, null, null, null, null, null, 1046520);
    }

    @NotNull
    public static String b0(Float f10) {
        boolean z10;
        if (f10 == null) {
            return "";
        }
        boolean z11 = false;
        boolean z12 = true;
        if (f10.floatValue() == 0.0f) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            if (f10.floatValue() == 0.0f) {
                z11 = true;
            }
            z12 = z11;
        }
        if (z12) {
            return "0";
        }
        return f10.toString();
    }

    @NotNull
    public final tr.b<Pair<xl.p, Boolean>> A0() {
        return this.f34625w0;
    }

    @NotNull
    public final tr.b<xl.v0> A1() {
        return this.L3;
    }

    @NotNull
    public final tr.b<hm.g> B0() {
        return this.f34554h0;
    }

    public final boolean B1() {
        if (this.L.x() == an.l.V2) {
            return true;
        }
        return false;
    }

    @NotNull
    public final tr.b<String> C0() {
        return this.W;
    }

    public final boolean C1() {
        gk.s sVar;
        xl.y yVar = this.f34605r3;
        if (yVar != null) {
            sVar = yVar.f36183l;
        } else {
            sVar = null;
        }
        if (sVar == gk.s.FLOWER) {
            return true;
        }
        return false;
    }

    @NotNull
    public final tr.b<xl.y> D0() {
        return this.f34537d0;
    }

    public final void D1() {
        hr.h0 r10 = this.F.s2(true).r(vq.b.a());
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        or.a.a(or.c.h(r10, null, null, new k(), 3), this.f29715i);
    }

    @NotNull
    public final tr.b<String> E0() {
        return this.f34564j0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E1(Integer num) {
        h1.o<String> oVar = this.f34644z1;
        h1.o<String> oVar2 = this.f34638y1;
        String str = null;
        if (num == null) {
            oVar2.s(null);
            oVar.s(null);
            return;
        }
        this.f34622v1 = num;
        h1.r rVar = (h1.r) lj.h.d(this.t1);
        if (rVar != null) {
            oVar2.s(rVar.get(num.intValue()));
            xl.u uVar = this.f34626w1.f15070b;
            if (uVar != null) {
                str = uVar.f36136c;
            }
            if (str == null) {
                str = "";
            }
            oVar.s(str);
        }
    }

    @NotNull
    public final tr.b<xl.j1> F0() {
        return this.f34637y0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006e, code lost:
    
        if (r2 == null) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F1(int i10) {
        Float f10;
        xl.w wVar;
        Object next;
        boolean z10;
        xl.w wVar2;
        xl.x xVar;
        String str;
        Integer num = null;
        if (this.f34617u1 != i10) {
            this.f34617u1 = i10;
            this.f34622v1 = null;
        }
        xl.v vVar = (xl.v) this.f34608s1.get(i10);
        if (vVar == null) {
            xl.y yVar = this.f34605r3;
            if (yVar != null) {
                str = (String) yVar.T.getValue();
            } else {
                str = null;
            }
            Intrinsics.checkNotNullParameter("", "name");
            if (str == null) {
                str = "";
            }
            vVar = new xl.v(0, "", "", new xl.w(str, 0.0f, null), zr.b0.f39229a);
        }
        lj.i0.a(this.t1, vVar.f36151e);
        h1.o<xl.v> oVar = this.f34632x1;
        oVar.s(vVar);
        xl.v vVar2 = oVar.f15070b;
        if (vVar2 != null && (wVar2 = vVar2.f36150d) != null && (xVar = wVar2.f36159c) != null) {
            if (this.C1.f15071b >= xVar.f36164a) {
                f10 = Float.valueOf(xVar.f36165b);
            } else {
                f10 = Float.valueOf(wVar2.f36158b);
            }
        }
        xl.v vVar3 = oVar.f15070b;
        if (vVar3 != null && (wVar = vVar3.f36150d) != null) {
            f10 = Float.valueOf(wVar.f36158b);
        } else {
            f10 = null;
        }
        this.A1.s(f10);
        Integer num2 = this.f34622v1;
        List<String> list = vVar.f36151e;
        if (num2 != null) {
            if (list.size() > num2.intValue()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                num2 = null;
            }
            if (num2 != null) {
                num = num2;
                E1(num);
            }
        }
        zr.f0 f0Var = (zr.f0) zr.z.S(list).iterator();
        if (!f0Var.hasNext()) {
            next = null;
        } else {
            next = f0Var.next();
            if (f0Var.hasNext()) {
                String str2 = (String) ((IndexedValue) next).f21788b;
                do {
                    Object next2 = f0Var.next();
                    String str3 = (String) ((IndexedValue) next2).f21788b;
                    if (str2.compareTo(str3) < 0) {
                        next = next2;
                        str2 = str3;
                    }
                } while (f0Var.hasNext());
            }
        }
        IndexedValue indexedValue = (IndexedValue) next;
        if (indexedValue != null) {
            num = Integer.valueOf(indexedValue.f21787a);
        }
        E1(num);
    }

    @NotNull
    public final tr.b<Pair<String, String>> G0() {
        return this.U3;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G1() {
        String str;
        String str2;
        String str3;
        boolean z10;
        String str4;
        String str5;
        String str6;
        xl.s0 s0Var;
        String str7;
        xl.w0 w0Var;
        String str8;
        xl.d0 d0Var;
        String str9;
        boolean z11;
        xl.s0 s0Var2;
        xl.d0 d0Var2;
        xl.w0 w0Var2;
        a.C0488a c0488a = vt.a.f33658a;
        q8.a aVar = this.Q;
        boolean c10 = aVar.c();
        xl.y0 W0 = W0();
        if (W0 != null && (w0Var2 = W0.h) != null) {
            str = w0Var2.f36160a;
        } else {
            str = null;
        }
        xl.y0 W02 = W0();
        if (W02 != null && (d0Var2 = W02.f36201b) != null) {
            str2 = d0Var2.f35844a;
        } else {
            str2 = null;
        }
        xl.y0 W03 = W0();
        if (W03 != null && (s0Var2 = W03.f36208j) != null) {
            str3 = s0Var2.f36071a;
        } else {
            str3 = null;
        }
        c0488a.a("onBackInStockClick() called isLoggedIn: " + c10 + ", size " + str + " color " + str2 + " pld - " + str3, new Object[0]);
        hj.a.b(this.H, "Products", "Click_BackInStock", null, 0L, this.D3, null, null, null, null, null, null, null, null, null, 131004);
        hj.j.t(this.I, "Products", "Click_BackInStock", null, null, null, null, null, this.D3, null, null, null, null, null, null, null, null, null, null, null, 1048316);
        if (aVar.c()) {
            tj.a aVar2 = this.B3;
            if (aVar2 != null && aVar2.f31711c) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                z10 = true;
                if (!z10) {
                    String str10 = this.D3;
                    if (str10 != null) {
                        if (W0() != null) {
                            String str11 = this.f34557h3;
                            if (str11 != null) {
                                xl.y0 W04 = W0();
                                if (W04 == null || (d0Var = W04.f36201b) == null || (str9 = d0Var.f35844a) == null) {
                                    str4 = "";
                                } else {
                                    str4 = str9;
                                }
                                xl.y0 W05 = W0();
                                if (W05 == null || (w0Var = W05.h) == null || (str8 = w0Var.f36160a) == null) {
                                    str5 = "";
                                } else {
                                    str5 = str8;
                                }
                                xl.y0 W06 = W0();
                                if (W06 == null || (s0Var = W06.f36208j) == null || (str7 = s0Var.f36071a) == null) {
                                    str6 = "";
                                } else {
                                    str6 = str7;
                                }
                                this.f34616u0.c(new RegistrationItem(str10, str11, str4, str5, str6));
                                return;
                            }
                            Intrinsics.k("productId");
                            throw null;
                        }
                        c0488a.b(a0.f.i("onBackInStockClick()  l2id - ", str10, ", selectedSku Not Found"), new Object[0]);
                        return;
                    }
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                this.f34612t0.c(Integer.valueOf(R.string.text_bis_login_required));
                this.C3 = new androidx.activity.n(this, 15);
                return;
            }
        }
        z10 = false;
        if (!z10) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        if (r2 != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H() {
        boolean z10;
        boolean z11;
        boolean z12;
        ArrayList arrayList = this.f34566j2;
        if (arrayList.isEmpty()) {
            xl.y yVar = this.f34605r3;
            if (yVar != null) {
                Map<String, xl.l0> map = yVar.f36176d;
                if (map != null && !map.isEmpty()) {
                    z12 = false;
                } else {
                    z12 = true;
                }
            }
            arrayList.add(xl.l0.f35965l);
        }
        h1.l lVar = this.f34571k2;
        lVar.clear();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            xl.l0 l0Var = (xl.l0) it.next();
            boolean z13 = this.m4;
            l0Var.getClass();
            ArrayList arrayList3 = new ArrayList();
            if (z13) {
                if (l0Var.f35967b.length() > 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    arrayList3.add(new xl.l0(l0Var.f35966a, l0Var.f35967b, null, l0Var.f35969d, l0Var.f35972g, l0Var.f35971f, l0Var.f35970e));
                }
            }
            if (l0Var.f35966a.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                arrayList3.add(new xl.l0(l0Var.f35966a, "", l0Var.f35968c, l0Var.f35969d, l0Var.f35972g, l0Var.f35971f, l0Var.f35970e));
            }
            zr.u.l(arrayList3, arrayList2);
        }
        lVar.addAll(arrayList2);
    }

    @NotNull
    public final tr.b<Pair<String, String>> H0() {
        return this.f34579m0;
    }

    public final void H1(@NotNull t.f item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.W3.c(item);
        hj.j.t(this.I, item.a(), "click_banner", item.b(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0054 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I(@NotNull xl.e0 item, boolean z10) {
        int i10;
        ArrayList arrayList;
        List<xl.l0> list;
        boolean z11;
        boolean c10;
        String str;
        boolean z12;
        String str2;
        Intrinsics.checkNotNullParameter(item, "item");
        ArrayList arrayList2 = this.f34542e1;
        int indexOf = arrayList2.indexOf(item);
        if (indexOf == -1) {
            return;
        }
        this.f34580m1 = item.f35859c;
        this.f34565j1.s(item);
        this.f34594p1 = Integer.valueOf(indexOf);
        ArrayList arrayList3 = this.f34547f1;
        ArrayList arrayList4 = new ArrayList(zr.q.i(arrayList3));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            xl.x0 x0Var = (xl.x0) it.next();
            xl.y yVar = this.f34605r3;
            ArrayList<xl.y0> arrayList5 = null;
            if (yVar != null) {
                String str3 = x0Var.f36168c;
                List<xl.y0> list2 = yVar.f36184m;
                if (list2 != null) {
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj : list2) {
                        xl.y0 y0Var = (xl.y0) obj;
                        xl.d0 d0Var = y0Var.f36201b;
                        if (d0Var != null) {
                            str = d0Var.f35844a;
                        } else {
                            str = null;
                        }
                        if (Intrinsics.a(str, item.f35858b)) {
                            xl.w0 w0Var = y0Var.h;
                            if (w0Var != null) {
                                str2 = w0Var.f36160a;
                            } else {
                                str2 = null;
                            }
                            if (Intrinsics.a(str2, str3)) {
                                z12 = true;
                                if (!z12) {
                                    arrayList6.add(obj);
                                }
                            }
                        }
                        z12 = false;
                        if (!z12) {
                        }
                    }
                    arrayList5 = arrayList6;
                }
            }
            if (arrayList5 != null && !arrayList5.isEmpty()) {
                for (xl.y0 y0Var2 : arrayList5) {
                    if (this.L.G0() && this.f34556h2) {
                        String str4 = y0Var2.f36202c;
                        c10 = false;
                    } else {
                        c10 = y0Var2.c();
                    }
                    if (c10) {
                        z11 = true;
                        break;
                    }
                }
            }
            z11 = false;
            String str5 = x0Var.f36166a;
            String str6 = x0Var.f36167b;
            String code = x0Var.f36168c;
            String displayCode = x0Var.f36169d;
            boolean z13 = x0Var.f36170e;
            boolean z14 = x0Var.f36172g;
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(displayCode, "displayCode");
            arrayList4.add(new xl.x0(str5, str6, code, displayCode, z13, z11, z14));
        }
        lj.i0.a(arrayList3, arrayList4);
        this.f34533c1.c(arrayList3);
        ArrayList arrayList7 = this.f34551g1;
        arrayList7.clear();
        xl.y yVar2 = this.f34605r3;
        if (yVar2 != null) {
            X1(yVar2);
        }
        this.f34538d1.c(arrayList7);
        if (!z10) {
            xl.y yVar3 = this.f34605r3;
            if (yVar3 != null && (list = yVar3.f36177e) != null) {
                i10 = list.size();
            } else {
                i10 = 0;
            }
            while (true) {
                arrayList = this.f34566j2;
                if (i10 >= arrayList.size()) {
                    break;
                } else {
                    arrayList.remove(0);
                }
            }
            xl.l0 l0Var = item.f35861e;
            if (l0Var != null) {
                arrayList.add(0, l0Var);
            }
            H();
        }
        J(0);
        this.f34528b1.c(arrayList2);
        updateStatus();
        R1();
    }

    @NotNull
    public final tr.b<xl.m1> I0() {
        return this.R0;
    }

    public final void I1(@NotNull hm.g item) {
        Intrinsics.checkNotNullParameter(item, "item");
        hj.a.b(this.H, "Products", "Click_Report", null, 0L, this.D3, null, null, null, null, null, null, null, null, null, 131004);
        this.f34554h0.c(item);
        this.C3 = new i.q(17, this, item);
    }

    public final void J(int i10) {
        boolean z10;
        String str;
        xl.l0 l0Var = (xl.l0) zr.z.w(i10, this.f34571k2);
        h1.n nVar = this.f34530b3;
        if (l0Var != null) {
            z10 = l0Var.b();
        } else {
            z10 = false;
        }
        nVar.s(z10);
        String str2 = null;
        if (l0Var != null) {
            str = l0Var.f35968c;
        } else {
            str = null;
        }
        h1.o<String> oVar = this.f34555h1;
        oVar.s(str);
        if (l0Var != null) {
            str2 = l0Var.f35969d;
        }
        this.f34560i1.s(str2);
        if (this.W1.f15069b && oVar.f15070b != null) {
            hj.a.b(this.H, "Products", "Display", "ModelSize", 0L, this.D3, null, null, null, null, null, null, null, null, null, 131000);
        }
    }

    @NotNull
    public final tr.b<an.o1> J0() {
        return this.T3;
    }

    public final void J1() {
        wq.j<xl.y> w32 = this.f34636y.w3();
        k1 k1Var = new k1(this);
        w32.getClass();
        hr.f0 f0Var = new hr.f0(w32, k1Var);
        wq.o oVar = this.S;
        hr.s0 x10 = f0Var.x(oVar);
        wq.o oVar2 = this.R;
        hr.h0 r10 = x10.r(oVar2);
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        cr.k h10 = or.c.h(r10, l1.f34733a, null, new m1(this), 2);
        xq.a aVar = this.f34641y4;
        or.a.a(h10, aVar);
        hr.h0 r11 = this.E.C2().x(oVar).h(100L, TimeUnit.MILLISECONDS).r(oVar2);
        Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
        or.a.a(or.c.h(r11, n1.f34752a, null, new o1(this), 2), aVar);
        if (this.f34628w3) {
            Z();
            D1();
        }
    }

    public final void K(@NotNull hm.g item, @NotNull gm.a feedbackType) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(feedbackType, "feedbackType");
        Integer num = item.f16012r;
        if (num != null) {
            int intValue = num.intValue();
            Integer num2 = item.f16013s;
            if (num2 != null) {
                xq.b m4 = this.f34636y.w4(intValue, num2.intValue(), feedbackType).m();
                Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
                or.a.a(m4, this.f29715i);
                return;
            }
            throw new IllegalStateException("Required value was null.".toString());
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    @NotNull
    public final tr.b<String> K0() {
        return this.Y;
    }

    public final void K1(@NotNull gk.v reviewType) {
        String str;
        String str2;
        Unit unit;
        String str3;
        String str4;
        boolean z10;
        Intrinsics.checkNotNullParameter(reviewType, "reviewType");
        if (this.P1.f15072b > 0) {
            hj.j jVar = this.I;
            String lowerCase = reviewType.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            xl.y yVar = this.f34605r3;
            String str5 = null;
            if (yVar != null) {
                str = yVar.f36174b;
            } else {
                str = null;
            }
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            hj.j.t(jVar, "review", "click_review", lowerCase, null, null, str2, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048536);
            if (this.L.T0()) {
                String str6 = this.f34557h3;
                if (str6 != null) {
                    xl.y yVar2 = this.f34605r3;
                    if (yVar2 != null) {
                        str5 = yVar2.h;
                    }
                    if (str5 == null) {
                        str3 = "";
                    } else {
                        str3 = str5;
                    }
                    String str7 = this.f34572k3;
                    if (str7 == null) {
                        str4 = "";
                    } else {
                        str4 = str7;
                    }
                    boolean C1 = C1();
                    xl.y yVar3 = this.f34605r3;
                    if (yVar3 != null) {
                        z10 = yVar3.L;
                    } else {
                        z10 = false;
                    }
                    this.X.c(new xl.f1(str6, str3, str4, C1, z10));
                    return;
                }
                Intrinsics.k("productId");
                throw null;
            }
            String str8 = this.f34572k3;
            tr.b<String> bVar = this.W;
            if (str8 != null) {
                String str9 = this.f34557h3;
                if (str9 != null) {
                    bVar.c(str9 + "/" + str8);
                    unit = Unit.f21786a;
                } else {
                    Intrinsics.k("productId");
                    throw null;
                }
            } else {
                unit = null;
            }
            if (unit == null) {
                String str10 = this.f34557h3;
                if (str10 != null) {
                    bVar.c(str10);
                } else {
                    Intrinsics.k("productId");
                    throw null;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000f, code lost:
    
        if (r1.f31711c == true) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L() {
        boolean z10;
        androidx.appcompat.widget.d1 d1Var = new androidx.appcompat.widget.d1(this, 20);
        tj.a aVar = this.B3;
        if (aVar != null) {
            z10 = true;
        }
        z10 = false;
        if (z10) {
            d1Var.run();
            return;
        }
        vt.a.f33658a.a("fetchBasket is executed without linkage", new Object[0]);
        this.C3 = d1Var;
        this.f34559i0.c(a.STORE_INVENTORY_PURCHASE);
    }

    @NotNull
    public final tr.b<an.o1> L0() {
        return this.Z;
    }

    public final void L1() {
        xl.y yVar;
        xl.y0 W0 = W0();
        boolean z10 = false;
        if (W0 != null && !W0.A) {
            z10 = true;
        }
        if (z10) {
            this.f34607s0.c(an.o1.f1589a);
        } else if (this.F3 && (yVar = this.f34605r3) != null) {
            this.f34537d0.c(yVar);
        }
    }

    public final void M() {
        String str = this.f34557h3;
        if (str != null) {
            hr.h0 r10 = this.G.Z3(str).r(this.R);
            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
            or.a.a(or.c.h(r10, e.f34664a, null, new f(), 2), this.f29715i);
            return;
        }
        Intrinsics.k("productId");
        throw null;
    }

    @NotNull
    public final tr.b<Pair<String, String>> M0() {
        return this.C0;
    }

    public final void M1(@NotNull j2 kind) {
        String str;
        boolean z10;
        Intrinsics.checkNotNullParameter(kind, "kind");
        hj.j.t(this.I, "product_detail", "click_size_chart", kind.getLabel(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
        boolean z11 = this.f34563i4.f15069b;
        tr.b<p3> bVar = this.V;
        if (z11) {
            k7.b bVar2 = this.O;
            String d5 = bVar2.d();
            String locale = this.P.getLocale();
            String str2 = this.f34557h3;
            if (str2 != null) {
                StringBuilder m4 = a2.p.m(d5, "/");
                ag.x.m(m4, bVar2.f20611b, "/", locale, "/products/");
                String n10 = a0.a.n(m4, str2, "/size");
                ArrayList arrayList = new ArrayList();
                if (lj.o0.f(this.f34584n1)) {
                    arrayList.add("sizeCode=" + this.f34584n1);
                }
                String z12 = zr.z.z(arrayList, "&", null, null, null, 62);
                if (z12.length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    n10 = ag.x.h(n10, "?", z12);
                }
                bVar.c(new d3(n10));
                ho.h.f16129y0.getClass();
                ho.h hVar = ho.h.A0;
                if (hVar != null) {
                    hVar.s0();
                    return;
                }
                return;
            }
            Intrinsics.k("productId");
            throw null;
        }
        xl.y yVar = this.f34605r3;
        if (yVar != null && (str = yVar.f36192v) != null) {
            bVar.c(new d3(str));
            ho.h.f16129y0.getClass();
            ho.h hVar2 = ho.h.A0;
            if (hVar2 != null) {
                hVar2.s0();
            }
        }
    }

    public final void N() {
        wm.i iVar = this.f34643z0.f34814b;
        wl.b0 b0Var = this.f34636y;
        b0Var.Y3(iVar);
        if (this.L.T()) {
            or.a.a(or.c.d(b0Var.u3(), p1.f34757a, new q1(this)), this.f29715i);
        }
    }

    @NotNull
    public final tr.b<Pair<String, String>> N0() {
        return this.E0;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N1(xl.m1 m1Var) {
        long j10;
        xl.m1 m1Var2;
        gk.l lVar;
        boolean z10;
        this.M2 = m1Var;
        xl.y0 W0 = W0();
        if (W0 != null) {
            if (W0.f36211m && W0.f36210l) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 && W0.f36209k > 0) {
                j10 = 1;
                m1Var2 = this.M2;
                gk.l lVar2 = null;
                if (m1Var2 == null) {
                    lVar = m1Var2.f36009i;
                } else {
                    lVar = null;
                }
                if (lVar != gk.l.RECOMMEND) {
                    hj.a.b(this.H, "Products", "Click_StoreInventory", "Recommend", j10, this.D3, null, null, null, null, null, null, null, null, null, 130992);
                    hj.j.t(this.I, "store_inventory", "click_store_inventory", "recommend", null, null, null, null, this.D3, null, Long.valueOf(j10), null, null, null, null, null, null, null, null, null, 1047288);
                } else {
                    if (m1Var2 != null) {
                        lVar2 = m1Var2.f36009i;
                    }
                    if (lVar2 == gk.l.NEAREST) {
                        hj.a.b(this.H, "Products", "Click_StoreInventory", "Geo", j10, this.D3, null, null, null, null, null, null, null, null, null, 130992);
                        hj.j.t(this.I, "store_inventory", "click_store_inventory", "geo", null, null, null, null, this.D3, null, Long.valueOf(j10), null, null, null, null, null, null, null, null, null, 1047288);
                    }
                }
                hj.j jVar = this.I;
                jVar.getClass();
                jVar.d(new Bundle(0), "add_to_op");
                this.f34603r0.c(new Pair<>(Boolean.FALSE, Boolean.valueOf(true ^ this.G2)));
            }
        }
        j10 = 0;
        m1Var2 = this.M2;
        gk.l lVar22 = null;
        if (m1Var2 == null) {
        }
        if (lVar != gk.l.RECOMMEND) {
        }
        hj.j jVar2 = this.I;
        jVar2.getClass();
        jVar2.d(new Bundle(0), "add_to_op");
        this.f34603r0.c(new Pair<>(Boolean.FALSE, Boolean.valueOf(true ^ this.G2)));
    }

    public final void O() {
        String str;
        String str2;
        String str3;
        String str4;
        gk.l lVar = this.H2.f15070b;
        if (lVar != gk.l.UNKNOWN && this.L.S0()) {
            xl.y0 W0 = W0();
            String str5 = null;
            if (W0 != null) {
                str = W0.f36204e;
            } else {
                str = null;
            }
            if (lVar != null) {
                ArrayList X0 = X0();
                if (c0()) {
                    str4 = this.D3;
                } else {
                    str4 = null;
                }
                this.f34636y.d4(str, X0, str4, lVar);
            }
            if (!this.R2.f15069b || !this.S2.f15069b) {
                xl.y0 W02 = W0();
                if (W02 != null) {
                    str2 = W02.f36204e;
                } else {
                    str2 = null;
                }
                if (str2 != null) {
                    String str6 = this.f34540d3;
                    xl.y0 W03 = W0();
                    if (W03 != null) {
                        str3 = W03.f36204e;
                    } else {
                        str3 = null;
                    }
                    if (!Intrinsics.a(str6, str3)) {
                        hj.a.b(this.H, "Products", "Display_StoreInventory", "NotPermitted", 0L, this.D3, null, null, null, null, null, null, null, null, null, 130992);
                        hj.j.t(this.I, "store_inventory", "display_store_inventory", "not_permitted", null, null, null, null, this.D3, 0, null, null, null, null, null, null, null, null, null, null, 1047800);
                    }
                }
            }
            xl.y0 W04 = W0();
            if (W04 != null) {
                str5 = W04.f36204e;
            }
            this.f34540d3 = str5;
        }
    }

    @NotNull
    public final tr.b<wm.f> O0() {
        return this.D0;
    }

    public final void O1(@NotNull xl.c1 item, @NotNull xl.e1 type) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(type, "type");
        this.A0.c(new Pair<>(item, type));
        int i10 = c.f34660c[type.ordinal()];
        h1.o<String> oVar = this.R1;
        if (i10 != 1) {
            if (i10 == 2) {
                hj.a.b(this.H, "Styling", "Click_Styling", "StyleHint", 0L, this.D3, null, null, null, null, null, null, item.b(), null, null, 122808);
                hj.j.t(this.I, "stylehint", "click_styling", item.b(), null, null, oVar.f15070b, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048536);
                return;
            }
            return;
        }
        hj.a.b(this.H, "Styling", "Click_Styling", "StylingBook", 0L, this.D3, null, null, null, null, null, item.b(), null, null, null, 126904);
        hj.j.t(this.I, "styling", "click_styling", item.b(), null, null, oVar.f15070b, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048536);
    }

    @NotNull
    public final tr.b<an.o1> P() {
        return this.H0;
    }

    @NotNull
    public final tr.b<Pair<xl.c1, xl.e1>> P0() {
        return this.A0;
    }

    public final void P1(@NotNull xl.e1 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i10 = c.f34660c[type.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                hj.j.t(this.I, "stylehint", "click_view_more", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048572);
            }
        } else {
            hj.j.t(this.I, "styling", "click_view_more", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048572);
        }
        String str = this.f34557h3;
        if (str != null) {
            this.B0.c(new b(str, this.R1.f15070b, this.D3, type));
            ho.h.f16129y0.getClass();
            ho.h hVar = ho.h.A0;
            if (hVar != null) {
                hVar.s0();
                return;
            }
            return;
        }
        Intrinsics.k("productId");
        throw null;
    }

    @NotNull
    public final tr.b<an.o1> Q() {
        return this.Z0;
    }

    @NotNull
    public final tr.b<b> Q0() {
        return this.B0;
    }

    public final void Q1() {
        cr.k h10 = or.c.h(this.f34642z.m4(), null, null, new w(), 3);
        xq.a aVar = this.f29715i;
        or.a.a(h10, aVar);
        wl.b0 b0Var = this.f34636y;
        hr.a0 i12 = b0Var.i1();
        wq.o oVar = this.R;
        hr.h0 r10 = i12.r(oVar);
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        or.a.a(or.c.h(r10, null, null, new h0(), 3), aVar);
        hr.a0 v4 = b0Var.v();
        s0 s0Var = new s0();
        v4.getClass();
        hr.x xVar = new hr.x(v4, s0Var);
        Intrinsics.checkNotNullExpressionValue(xVar, "flatMapSingle(...)");
        or.a.a(or.c.h(xVar, null, null, new u0(), 3), aVar);
        hr.h0 r11 = b0Var.M1().r(oVar);
        Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
        or.a.a(or.c.h(r11, null, null, new v0(), 3), aVar);
        or.a.a(or.c.h(b0Var.d0(), null, null, new w0(), 3), aVar);
        hr.h0 r12 = b0Var.U().r(oVar);
        x0 x0Var = new x0();
        a.m mVar = ar.a.f6230e;
        a.h hVar = ar.a.f6228c;
        xq.b v10 = r12.v(x0Var, mVar, hVar);
        Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
        or.a.a(v10, aVar);
        hr.h0 r13 = b0Var.b4().r(oVar);
        Intrinsics.checkNotNullExpressionValue(r13, "observeOn(...)");
        or.a.a(or.c.h(r13, y0.f34707a, null, new z0(), 2), aVar);
        xq.b v11 = b0Var.K4().v(new m(), mVar, hVar);
        Intrinsics.checkNotNullExpressionValue(v11, "subscribe(...)");
        or.a.a(v11, aVar);
        xq.b v12 = b0Var.Y4().v(new n(), mVar, hVar);
        Intrinsics.checkNotNullExpressionValue(v12, "subscribe(...)");
        or.a.a(v12, aVar);
        xq.b v13 = b0Var.D4().v(new o(), mVar, hVar);
        Intrinsics.checkNotNullExpressionValue(v13, "subscribe(...)");
        or.a.a(v13, aVar);
        xq.b v14 = this.C.j().v(new p(), mVar, hVar);
        Intrinsics.checkNotNullExpressionValue(v14, "subscribe(...)");
        or.a.a(v14, aVar);
        xq.b v15 = b0Var.T3().r(oVar).v(new q(), mVar, hVar);
        Intrinsics.checkNotNullExpressionValue(v15, "subscribe(...)");
        or.a.a(v15, aVar);
        xq.b v16 = b0Var.H1().r(oVar).v(new r(), mVar, hVar);
        Intrinsics.checkNotNullExpressionValue(v16, "subscribe(...)");
        or.a.a(v16, aVar);
        hr.h0 r14 = this.G0.h(50L, TimeUnit.MILLISECONDS).r(oVar);
        Intrinsics.checkNotNullExpressionValue(r14, "observeOn(...)");
        or.a.a(or.c.h(r14, null, null, new s(), 3), aVar);
        hr.h0 r15 = b0Var.D("screen_pdp_people_also_viewed").r(oVar);
        Intrinsics.checkNotNullExpressionValue(r15, "observeOn(...)");
        or.a.a(or.c.h(r15, null, null, new t(), 3), aVar);
        hr.h0 r16 = b0Var.D("screen_pdp_frequently_bought_together").r(oVar);
        Intrinsics.checkNotNullExpressionValue(r16, "observeOn(...)");
        or.a.a(or.c.h(r16, null, null, new u(), 3), aVar);
        hr.h0 r17 = b0Var.Z0().r(oVar);
        Intrinsics.checkNotNullExpressionValue(r17, "observeOn(...)");
        or.a.a(or.c.h(r17, null, null, new v(), 3), aVar);
        hr.h0 r18 = b0Var.i0().r(oVar);
        Intrinsics.checkNotNullExpressionValue(r18, "observeOn(...)");
        or.a.a(or.c.h(r18, null, null, new x(), 3), aVar);
        hr.h0 r19 = b0Var.Q().r(oVar);
        Intrinsics.checkNotNullExpressionValue(r19, "observeOn(...)");
        or.a.a(or.c.h(r19, null, null, new y(), 3), aVar);
        or.a.a(or.c.h(b0Var.q5(), null, null, new z(), 3), aVar);
        or.a.a(or.c.h(b0Var.V4(), null, null, new a0(), 3), aVar);
        hr.h0 r20 = b0Var.h2().r(oVar);
        Intrinsics.checkNotNullExpressionValue(r20, "observeOn(...)");
        or.a.a(or.c.h(r20, null, null, new b0(), 3), aVar);
        or.a.a(or.c.h(b0Var.P4(), null, null, new c0(), 3), aVar);
        k2 k2Var = this.A;
        or.a.a(or.c.h(k2Var.w1(), null, null, new d0(), 3), aVar);
        or.a.a(or.c.h(k2Var.Q2(), null, null, new e0(), 3), aVar);
        or.a.a(or.c.h(b0Var.p5(), null, null, new f0(), 3), aVar);
        boolean V0 = this.L.V0();
        or.b bVar = or.b.f26907a;
        if (V0) {
            wq.j<wk.a> source1 = this.N.V3("l4");
            wq.j<IqChatSetting> source2 = this.f29722p.y();
            Intrinsics.checkNotNullParameter(source1, "source1");
            Intrinsics.checkNotNullParameter(source2, "source2");
            wq.j f10 = wq.j.f(source1, source2, bVar);
            Intrinsics.checkNotNullExpressionValue(f10, "Observable.combineLatest…> { t1, t2 -> t1 to t2 })");
            hr.h0 r21 = f10.j().r(vq.b.a());
            Intrinsics.checkNotNullExpressionValue(r21, "observeOn(...)");
            or.a.a(or.c.h(r21, g0.f34669a, null, new i0(), 2), aVar);
        } else {
            Boolean bool = Boolean.FALSE;
            this.f29723q.s(bool);
            this.f29724r.c(bool);
            x();
        }
        com.uniqlo.ja.catalogue.screen.storelist.a aVar2 = this.B;
        hr.h0 r22 = aVar2.U4().r(vq.b.a());
        Intrinsics.checkNotNullExpressionValue(r22, "observeOn(...)");
        or.a.a(or.c.h(r22, null, null, new j0(), 3), aVar);
        hr.h0 r23 = aVar2.e4().r(vq.b.a());
        Intrinsics.checkNotNullExpressionValue(r23, "observeOn(...)");
        or.a.a(or.c.h(r23, null, null, new k0(), 3), aVar);
        or.a.a(or.c.h(aVar2.d0(), null, null, new l0(), 3), aVar);
        hr.a0 source12 = aVar2.d0();
        wq.j<mm.e> source22 = aVar2.a0();
        Intrinsics.checkNotNullParameter(source12, "source1");
        Intrinsics.checkNotNullParameter(source22, "source2");
        wq.j f11 = wq.j.f(source12, source22, bVar);
        Intrinsics.checkNotNullExpressionValue(f11, "Observable.combineLatest…> { t1, t2 -> t1 to t2 })");
        or.a.a(or.c.h(f11, null, null, new m0(), 3), aVar);
        or.a.a(or.c.h(a2.p.h(aVar2.v4(), "observeOn(...)"), null, null, new n0(), 3), aVar);
        or.a.a(or.c.h(a2.p.h(aVar2.k2(), "observeOn(...)"), null, null, new o0(), 3), aVar);
        tr.a<Boolean> source13 = this.f34639y2;
        Intrinsics.checkNotNullParameter(source13, "source1");
        tr.a<Boolean> source23 = this.f34645z2;
        Intrinsics.checkNotNullParameter(source23, "source2");
        wq.j f12 = wq.j.f(source13, source23, bVar);
        Intrinsics.checkNotNullExpressionValue(f12, "Observable.combineLatest…> { t1, t2 -> t1 to t2 })");
        or.a.a(or.c.h(f12, null, null, new p0(), 3), aVar);
        hr.f0 n42 = b0Var.n4();
        wq.o oVar2 = this.S;
        hr.h0 r24 = n42.x(oVar2).r(oVar);
        Intrinsics.checkNotNullExpressionValue(r24, "observeOn(...)");
        or.a.a(or.c.h(r24, null, null, new q0(), 3), aVar);
        hr.h0 r25 = b0Var.o5().x(oVar2).r(oVar);
        Intrinsics.checkNotNullExpressionValue(r25, "observeOn(...)");
        or.a.a(or.c.h(r25, null, null, new r0(), 3), aVar);
        or.a.a(or.c.h(b0Var.L3(), null, null, new t0(), 3), aVar);
        hr.h0 r26 = b0Var.x0().x(oVar2).r(oVar);
        Intrinsics.checkNotNullExpressionValue(r26, "observeOn(...)");
        or.a.a(or.c.h(r26, null, null, new w1(this), 3), aVar);
    }

    @NotNull
    public final wq.j<gk.n> R() {
        return this.f34523a1;
    }

    @NotNull
    public final tr.b<p3> R0() {
        return this.V;
    }

    /* JADX WARN: Code restructure failed: missing block: B:191:0x02b1, code lost:
    
        if (r4 != null) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x02d4, code lost:
    
        if (r4 != null) goto L214;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:229:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R1() {
        String str;
        xl.j jVar;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        xl.y0 W0;
        List<xl.g0> list;
        xl.g0 g0Var;
        ProductFlags.NameWording nameWording;
        String flagWithTime;
        String str2;
        String month;
        boolean z15;
        boolean z16;
        boolean z17;
        xl.y0 W02;
        List<xl.g0> list2;
        String flagWithTime2;
        String month2;
        String a10;
        String month3;
        String month4;
        boolean z18;
        List<xl.g0> list3;
        String flagWithTime3;
        String month5;
        String a11;
        String month6;
        String month7;
        Map<String, xl.i> map;
        Map<String, xl.j> map2;
        String str3;
        LinkedHashMap linkedHashMap = this.C4;
        xl.e0 e0Var = this.f34565j1.f15070b;
        xl.i iVar = null;
        String str4 = null;
        iVar = null;
        if (e0Var != null) {
            str = e0Var.f35858b;
        } else {
            str = null;
        }
        xl.h hVar = (xl.h) linkedHashMap.get(str);
        if (hVar != null && (map2 = hVar.f35905c) != null) {
            xl.x0 x0Var = this.f34570k1.f15070b;
            if (x0Var != null) {
                str3 = x0Var.f36168c;
            } else {
                str3 = null;
            }
            jVar = map2.get(str3);
        } else {
            jVar = null;
        }
        if (jVar != null && (map = jVar.f35929c) != null) {
            xl.t0 t0Var = this.f34575l1.f15070b;
            if (t0Var != null) {
                str4 = t0Var.f36117b;
            }
            iVar = map.get(str4);
        }
        if (iVar != null && iVar.f35910b) {
            z10 = true;
        } else {
            z10 = false;
        }
        int i10 = -529592811;
        h1.o<String> oVar = this.B4;
        gk.t tVar = this.J;
        if (z10) {
            xl.y0 W03 = W0();
            if (W03 != null && (list3 = W03.f36207i) != null) {
                List<xl.g0> list4 = list3;
                ArrayList arrayList = new ArrayList(zr.q.i(list4));
                for (xl.g0 g0Var2 : list4) {
                    ProductFlags.NameWording nameWording2 = g0Var2.h;
                    if (nameWording2 != null && (flagWithTime3 = nameWording2.getFlagWithTime()) != null) {
                        int hashCode = flagWithTime3.hashCode();
                        ProductFlags.NameWording nameWording3 = g0Var2.h;
                        if (hashCode != -2140160016) {
                            if (hashCode != i10) {
                                if (hashCode == 762455161 && flagWithTime3.equals("text_csoon_late")) {
                                    ProductFlags.Substitutions substitutions = nameWording3.getSubstitutions();
                                    if (substitutions != null && (month7 = substitutions.getMonth()) != null && (a11 = tVar.a(R.string.text_select_length_coming_soon_date_late, month7)) != null) {
                                    }
                                    a11 = "";
                                }
                                a11 = oVar.f15070b;
                            } else {
                                if (flagWithTime3.equals("text_csoon_mid")) {
                                    ProductFlags.Substitutions substitutions2 = nameWording3.getSubstitutions();
                                    if (substitutions2 != null && (month6 = substitutions2.getMonth()) != null && (a11 = tVar.a(R.string.text_select_length_coming_soon_date_mid, month6)) != null) {
                                    }
                                    a11 = "";
                                }
                                a11 = oVar.f15070b;
                            }
                        } else {
                            if (flagWithTime3.equals("text_csoon_early")) {
                                ProductFlags.Substitutions substitutions3 = nameWording3.getSubstitutions();
                                if (substitutions3 != null && (month5 = substitutions3.getMonth()) != null && (a11 = tVar.a(R.string.text_select_length_coming_soon_date_early, month5)) != null) {
                                }
                                a11 = "";
                            }
                            a11 = oVar.f15070b;
                        }
                        oVar.s(a11);
                        arrayList.add(Unit.f21786a);
                        i10 = -529592811;
                    } else {
                        return;
                    }
                }
            }
        } else {
            oVar.s("");
        }
        if (jVar != null) {
            z11 = Intrinsics.a(jVar.f35928b, Boolean.TRUE);
        } else {
            z11 = false;
        }
        h1.o<String> oVar2 = this.A4;
        if (z11) {
            String str5 = oVar.f15070b;
            if (str5 != null) {
                if (str5.length() == 0) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                if (z18) {
                    z17 = true;
                    if (z17 && (W02 = W0()) != null && (list2 = W02.f36207i) != null) {
                        List<xl.g0> list5 = list2;
                        ArrayList arrayList2 = new ArrayList(zr.q.i(list5));
                        for (xl.g0 g0Var3 : list5) {
                            ProductFlags.NameWording nameWording4 = g0Var3.h;
                            if (nameWording4 != null && (flagWithTime2 = nameWording4.getFlagWithTime()) != null) {
                                int hashCode2 = flagWithTime2.hashCode();
                                ProductFlags.NameWording nameWording5 = g0Var3.h;
                                if (hashCode2 != -2140160016) {
                                    if (hashCode2 != -529592811) {
                                        if (hashCode2 == 762455161 && flagWithTime2.equals("text_csoon_late")) {
                                            ProductFlags.Substitutions substitutions4 = nameWording5.getSubstitutions();
                                            if (substitutions4 != null && (month4 = substitutions4.getMonth()) != null && (a10 = tVar.a(R.string.text_select_size_coming_soon_date_late, month4)) != null) {
                                            }
                                            a10 = "";
                                        }
                                        a10 = oVar2.f15070b;
                                    } else {
                                        if (flagWithTime2.equals("text_csoon_mid")) {
                                            ProductFlags.Substitutions substitutions5 = nameWording5.getSubstitutions();
                                            if (substitutions5 != null && (month3 = substitutions5.getMonth()) != null && (a10 = tVar.a(R.string.text_select_size_coming_soon_date_mid, month3)) != null) {
                                            }
                                            a10 = "";
                                        }
                                        a10 = oVar2.f15070b;
                                    }
                                } else {
                                    if (flagWithTime2.equals("text_csoon_early")) {
                                        ProductFlags.Substitutions substitutions6 = nameWording5.getSubstitutions();
                                        if (substitutions6 != null && (month2 = substitutions6.getMonth()) != null && (a10 = tVar.a(R.string.text_select_size_coming_soon_date_early, month2)) != null) {
                                        }
                                        a10 = "";
                                    }
                                    a10 = oVar2.f15070b;
                                }
                                oVar2.s(a10);
                                arrayList2.add(Unit.f21786a);
                            } else {
                                return;
                            }
                        }
                    }
                }
            }
            z17 = false;
            if (z17) {
                List<xl.g0> list52 = list2;
                ArrayList arrayList22 = new ArrayList(zr.q.i(list52));
                while (r2.hasNext()) {
                }
            }
        } else {
            oVar2.s("");
        }
        if (hVar != null) {
            z12 = Intrinsics.a(hVar.f35904b, Boolean.TRUE);
        } else {
            z12 = false;
        }
        h1.o<String> oVar3 = this.f34647z4;
        if (z12) {
            String str6 = oVar2.f15070b;
            if (str6 != null) {
                if (str6.length() == 0) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                if (z16) {
                    z13 = true;
                    if (!z13) {
                        String str7 = oVar.f15070b;
                        if (str7 != null) {
                            if (str7.length() == 0) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            if (z15) {
                                z14 = true;
                                if (!z14 && (W0 = W0()) != null && (list = W0.f36207i) != null) {
                                    List<xl.g0> list6 = list;
                                    ArrayList arrayList3 = new ArrayList(zr.q.i(list6));
                                    Iterator<T> it = list6.iterator();
                                    while (it.hasNext() && (nameWording = (g0Var = (xl.g0) it.next()).h) != null && (flagWithTime = nameWording.getFlagWithTime()) != null) {
                                        int hashCode3 = flagWithTime.hashCode();
                                        ProductFlags.NameWording nameWording6 = g0Var.h;
                                        if (hashCode3 != -2140160016) {
                                            if (hashCode3 != -529592811) {
                                                if (hashCode3 == 762455161 && flagWithTime.equals("text_csoon_late")) {
                                                    ProductFlags.Substitutions substitutions7 = nameWording6.getSubstitutions();
                                                    if (substitutions7 != null) {
                                                        String month8 = substitutions7.getMonth();
                                                        if (month8 != null) {
                                                            str2 = tVar.a(R.string.text_select_color_coming_soon_date_late, month8);
                                                        }
                                                    }
                                                    str2 = "";
                                                }
                                                str2 = oVar3.f15070b;
                                            } else {
                                                if (flagWithTime.equals("text_csoon_mid")) {
                                                    ProductFlags.Substitutions substitutions8 = nameWording6.getSubstitutions();
                                                    if (substitutions8 != null) {
                                                        String month9 = substitutions8.getMonth();
                                                        if (month9 != null) {
                                                            str2 = tVar.a(R.string.text_select_color_coming_soon_date_mid, month9);
                                                        }
                                                    }
                                                    str2 = "";
                                                }
                                                str2 = oVar3.f15070b;
                                            }
                                        } else {
                                            if (flagWithTime.equals("text_csoon_early")) {
                                                ProductFlags.Substitutions substitutions9 = nameWording6.getSubstitutions();
                                                if (substitutions9 != null && (month = substitutions9.getMonth()) != null) {
                                                    str2 = tVar.a(R.string.text_select_color_coming_soon_date_early, month);
                                                    if (str2 != null) {
                                                    }
                                                }
                                                str2 = "";
                                            }
                                            str2 = oVar3.f15070b;
                                        }
                                        oVar3.s(str2);
                                        arrayList3.add(Unit.f21786a);
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                        z14 = false;
                        if (!z14) {
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
            }
            z13 = false;
            if (!z13) {
            }
        } else {
            oVar3.s("");
        }
    }

    @NotNull
    public final tr.b<String> S() {
        return this.f34591o3;
    }

    @NotNull
    public final tr.b<an.o1> S0() {
        return this.R4;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S1() {
        gk.r rVar;
        int i10;
        String str;
        String str2;
        xl.y0 W0 = W0();
        String str3 = null;
        if (W0 != null) {
            rVar = W0.f36216r;
        } else {
            rVar = null;
        }
        if (rVar == null) {
            i10 = -1;
        } else {
            i10 = c.f34658a[rVar.ordinal()];
        }
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    str2 = null;
                    if (str2 == null) {
                        hj.a aVar = this.H;
                        if (W0() != null) {
                            xl.y0 W02 = W0();
                            if (W02 != null) {
                                str3 = W02.f36202c;
                            }
                        } else {
                            str3 = "";
                        }
                        hj.a.b(aVar, "Products", "Display", str2, 0L, str3, null, null, null, null, null, null, null, null, null, 131000);
                        return;
                    }
                    return;
                }
                str = "BackOrder_OutofStock";
            } else {
                str = "BackOrder_LowStock";
            }
        } else {
            str = "BackOrder_InStock";
        }
        str2 = str;
        if (str2 == null) {
        }
    }

    @NotNull
    public final tr.b<an.o1> T() {
        return this.M0;
    }

    @NotNull
    public final String T0(boolean z10) {
        Object obj;
        String str;
        String str2;
        Iterator<T> it = this.M4.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                String str3 = ((hl.f) obj).f15979f;
                if (z10) {
                    str2 = "association_purchase";
                } else {
                    str2 = "association_view";
                }
                if (Intrinsics.a(str3, str2)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        hl.f fVar = (hl.f) obj;
        if (fVar == null || (str = fVar.f15974a) == null) {
            if (z10) {
                return "Frequently Bought Together";
            }
            return "People also viewed";
        }
        return str;
    }

    public final void T1(int i10, String str, String str2) {
        vt.a.f33658a.a(a0.a.l("PDP Video Analytics: ", str, ", ", str2), new Object[0]);
        hj.a.b(this.H, str, str2, null, i10 + 1, this.D3, null, null, null, null, null, null, null, null, null, 130996);
        hj.j.t(this.I, "product_detail", "start_video", this.R1.f15070b, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
    }

    @NotNull
    public final tr.b<an.o1> U() {
        return this.L0;
    }

    @NotNull
    public final wq.j<an.o1> U0() {
        return this.f34636y.h1();
    }

    public final void U1(xl.z zVar, xl.m0 m0Var) {
        if (B1()) {
            String str = m0Var.f35986f;
            String str2 = m0Var.f35998s;
            if (str2 == null) {
                str2 = "00";
            }
            this.Y3.c(new Pair<>(str, str2));
            return;
        }
        boolean z10 = true;
        boolean z11 = !m0Var.f35997r;
        Integer valueOf = Integer.valueOf(zVar.a().indexOf(m0Var));
        if (valueOf.intValue() < 0) {
            z10 = false;
        }
        if (!z10) {
            valueOf = null;
        }
        if (valueOf != null) {
            int intValue = valueOf.intValue();
            String name = m0Var.f35981a;
            String currency = m0Var.f35982b;
            float f10 = m0Var.f35983c;
            boolean z12 = m0Var.f35984d;
            String imageUrl = m0Var.f35985e;
            String productId = m0Var.f35986f;
            String l1Id = m0Var.f35987g;
            String str3 = m0Var.h;
            List<String> colorChip = m0Var.f35988i;
            int i10 = m0Var.f35989j;
            String rateCountText = m0Var.f35990k;
            float f11 = m0Var.f35991l;
            String str4 = m0Var.f35992m;
            String repColorDisplayCode = m0Var.f35993n;
            String repColorCode = m0Var.f35994o;
            List<xl.g0> list = m0Var.f35995p;
            String str5 = m0Var.f35996q;
            String str6 = m0Var.f35998s;
            Float f12 = m0Var.f35999t;
            String str7 = m0Var.u;
            List<am.i> list2 = m0Var.f36000v;
            String sizesDisplayText = m0Var.f36001w;
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(currency, "currency");
            Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(l1Id, "l1Id");
            Intrinsics.checkNotNullParameter(colorChip, "colorChip");
            Intrinsics.checkNotNullParameter(rateCountText, "rateCountText");
            Intrinsics.checkNotNullParameter(repColorDisplayCode, "repColorDisplayCode");
            Intrinsics.checkNotNullParameter(repColorCode, "repColorCode");
            Intrinsics.checkNotNullParameter(sizesDisplayText, "sizesDisplayText");
            xl.m0 m0Var2 = new xl.m0(name, currency, f10, z12, imageUrl, productId, l1Id, str3, colorChip, i10, rateCountText, f11, str4, repColorDisplayCode, repColorCode, list, str5, z11, str6, f12, str7, list2, sizesDisplayText);
            zVar.a().remove(intValue);
            zVar.a().add(intValue, m0Var2);
            if (z11) {
                this.D.u1(m0Var.f35986f, m0Var.f35981a, m0Var.f35987g, m0Var.f35994o, null, null, m0Var.h, true);
            } else {
                this.D.E2(new gk.k(m0Var.f35987g, m0Var.f35994o, null, null, m0Var.h));
            }
        }
    }

    @NotNull
    public final tr.b<Pair<Boolean, Boolean>> V() {
        return this.f34603r0;
    }

    @NotNull
    public final tr.a<List<hm.g>> V0() {
        return this.U0;
    }

    public final void V1(xl.y yVar) {
        List<hm.g> list = yVar.B;
        if (list != null) {
            this.U0.c(list);
            this.U2.s(list.isEmpty());
        }
    }

    @NotNull
    public final tr.b<an.o1> W() {
        return this.O2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x008f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[LOOP:0: B:15:0x004b->B:42:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xl.y0 W0() {
        String str;
        String str2;
        String str3;
        List<xl.y0> list;
        String str4;
        boolean z10;
        boolean z11;
        boolean z12;
        String str5;
        String str6;
        Integer num = this.f34594p1;
        Object obj = null;
        if (num != null) {
            str = ((xl.e0) this.f34542e1.get(num.intValue())).f35858b;
        } else {
            str = null;
        }
        Integer num2 = this.f34599q1;
        if (num2 != null) {
            str2 = ((xl.x0) this.f34547f1.get(num2.intValue())).f36168c;
        } else {
            str2 = null;
        }
        Integer num3 = this.r1;
        if (num3 != null) {
            str3 = ((xl.t0) this.f34551g1.get(num3.intValue())).f36117b;
        } else {
            str3 = null;
        }
        xl.y yVar = this.f34605r3;
        if (yVar == null || (list = yVar.f36184m) == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            xl.y0 y0Var = (xl.y0) next;
            xl.d0 d0Var = y0Var.f36201b;
            if (d0Var != null) {
                str4 = d0Var.f35844a;
            } else {
                str4 = null;
            }
            if (Intrinsics.a(str4, str)) {
                z10 = true;
                if (str2 != null) {
                    xl.w0 w0Var = y0Var.h;
                    if (w0Var != null) {
                        str6 = w0Var.f36160a;
                    } else {
                        str6 = null;
                    }
                    z11 = Intrinsics.a(str6, str2);
                } else {
                    z11 = true;
                }
                if (z11) {
                    if (str3 != null) {
                        xl.s0 s0Var = y0Var.f36208j;
                        if (s0Var != null) {
                            str5 = s0Var.f36071a;
                        } else {
                            str5 = null;
                        }
                        z12 = Intrinsics.a(str5, str3);
                    } else {
                        z12 = true;
                    }
                    if (z12) {
                        if (!z10) {
                            obj = next;
                            break;
                        }
                    }
                }
            }
            z10 = false;
            if (!z10) {
            }
        }
        return (xl.y0) obj;
    }

    public final void W1(@NotNull String productId, boolean z10, boolean z11, String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, boolean z12) {
        String str8;
        Intrinsics.checkNotNullParameter(productId, "productId");
        this.f34557h3 = productId;
        this.f34572k3 = str5;
        wl.b0 b0Var = this.f34636y;
        b0Var.l(productId, str5);
        this.f34642z.l(productId, str5);
        b0Var.X1(productId);
        this.R2.s(z10);
        this.S2.s(z11);
        if (str == null) {
            str8 = "";
        } else {
            str8 = str;
        }
        this.f34562i3 = str8;
        this.f34580m1 = str;
        this.f34584n1 = str2;
        this.f34589o1 = str3;
        this.f34567j3 = str4;
        this.f34577l3 = num;
        this.f34582m3 = str7;
        this.f34606r4 = z12;
        if (str6 != null && Intrinsics.a(str6, "showNeckSize")) {
            this.f34586n3.s(Integer.valueOf(R.string.text_size_colon));
        }
        this.K3 = new xl.v0(0, null, new ArrayList());
        ArrayList items = new ArrayList();
        Intrinsics.checkNotNullParameter(items, "items");
        h1.o<Integer> oVar = this.f34553g3;
        oVar.h(new a1(oVar, this));
        h1.o<xl.v> oVar2 = this.f34632x1;
        oVar2.h(new b1(oVar2, this));
    }

    @NotNull
    public final tr.b<mm.a> X() {
        return this.Q2;
    }

    @NotNull
    public final ArrayList X0() {
        String str;
        String str2;
        String str3;
        xl.s0 s0Var;
        xl.w0 w0Var;
        xl.d0 d0Var;
        String str4;
        xl.y0 W0 = W0();
        String str5 = null;
        if (W0 != null && (str4 = W0.f36204e) != null) {
            str = kotlin.text.r.Q(str4, "-");
        } else {
            str = null;
        }
        String str6 = "";
        if (str == null) {
            str = "";
        }
        xl.y0 W02 = W0();
        if (W02 != null && (d0Var = W02.f36201b) != null) {
            str2 = d0Var.f35845b;
        } else {
            str2 = null;
        }
        if (str2 == null) {
            str2 = "";
        }
        xl.y0 W03 = W0();
        if (W03 != null && (w0Var = W03.h) != null) {
            str3 = w0Var.f36161b;
        } else {
            str3 = null;
        }
        if (str3 == null) {
            str3 = "";
        }
        xl.y0 W04 = W0();
        if (W04 != null && (s0Var = W04.f36208j) != null) {
            str5 = s0Var.f36072b;
        }
        if (str5 != null) {
            str6 = str5;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("-");
        sb2.append(str2);
        sb2.append("-");
        sb2.append(str3);
        return zr.p.c(a0.a.n(sb2, "-", str6), str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00be A[EDGE_INSN: B:70:0x00be->B:71:0x00be BREAK  A[LOOP:2: B:50:0x0080->B:72:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[LOOP:2: B:50:0x0080->B:72:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X1(xl.y yVar) {
        Object obj;
        String str;
        String str2;
        xl.y0 y0Var;
        xl.y0 y0Var2;
        String str3;
        boolean z10;
        String str4;
        String str5;
        boolean c10;
        List<xl.s0> list = yVar.f36194x;
        ArrayList arrayList = this.f34551g1;
        xl.t0 t0Var = null;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (true) {
                boolean z11 = false;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((xl.s0) next).f36072b != null) {
                    z11 = true;
                }
                if (z11) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList(zr.q.i(arrayList2));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                xl.s0 s0Var = (xl.s0) it2.next();
                Integer num = this.f34594p1;
                if (num != null) {
                    str = ((xl.e0) this.f34542e1.get(num.intValue())).f35858b;
                } else {
                    str = null;
                }
                Integer num2 = this.f34599q1;
                if (num2 != null) {
                    str2 = ((xl.x0) this.f34547f1.get(num2.intValue())).f36168c;
                } else {
                    str2 = null;
                }
                String str6 = s0Var.f36071a;
                if (str6 == null) {
                    y0Var = yVar.c(str, str2);
                } else {
                    List<xl.y0> list2 = yVar.f36184m;
                    if (list2 != null) {
                        Iterator it3 = list2.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                y0Var2 = it3.next();
                                xl.y0 y0Var3 = (xl.y0) y0Var2;
                                xl.d0 d0Var = y0Var3.f36201b;
                                if (d0Var != null) {
                                    str3 = d0Var.f35844a;
                                } else {
                                    str3 = null;
                                }
                                if (Intrinsics.a(str3, str)) {
                                    xl.w0 w0Var = y0Var3.h;
                                    if (w0Var != null) {
                                        str4 = w0Var.f36160a;
                                    } else {
                                        str4 = null;
                                    }
                                    if (Intrinsics.a(str4, str2)) {
                                        xl.s0 s0Var2 = y0Var3.f36208j;
                                        if (s0Var2 != null) {
                                            str5 = s0Var2.f36071a;
                                        } else {
                                            str5 = null;
                                        }
                                        if (Intrinsics.a(str5, str6)) {
                                            z10 = true;
                                            if (!z10) {
                                                break;
                                            }
                                        }
                                    }
                                }
                                z10 = false;
                                if (!z10) {
                                }
                            } else {
                                y0Var2 = 0;
                                break;
                            }
                        }
                        y0Var = y0Var2;
                    } else {
                        y0Var = null;
                    }
                }
                if ((!this.L.G0() || !this.f34556h2) && y0Var != null) {
                    c10 = y0Var.c();
                } else {
                    c10 = false;
                }
                Boolean bool = Boolean.FALSE;
                Boolean bool2 = s0Var.f36074d;
                if (Intrinsics.a(bool2, bool)) {
                    String str7 = s0Var.f36073c;
                    String str8 = s0Var.f36071a;
                    if (str8 == null) {
                        str8 = "";
                    }
                    String str9 = s0Var.f36072b;
                    if (str9 == null) {
                        str9 = "";
                    }
                    arrayList.add(new xl.t0(str7, str8, str9, bool2.booleanValue(), c10));
                }
                arrayList3.add(Unit.f21786a);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it4 = arrayList.iterator();
            while (true) {
                if (it4.hasNext()) {
                    obj = it4.next();
                    if (Intrinsics.a(((xl.t0) obj).f36118c, this.f34589o1)) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            xl.t0 t0Var2 = (xl.t0) obj;
            if (t0Var2 == null) {
                int size = arrayList.size() - 1;
                if (size > 2) {
                    size = 2;
                }
                t0Var2 = (xl.t0) arrayList.get(size);
            }
            this.f34589o1 = t0Var2.f36118c;
            Integer valueOf = Integer.valueOf(arrayList.indexOf(t0Var2));
            this.r1 = valueOf;
            if (valueOf != null) {
                t0Var = (xl.t0) arrayList.get(valueOf.intValue());
            }
            this.f34575l1.s(t0Var);
        }
    }

    @NotNull
    public final tr.b<mm.f> Y() {
        return this.P2;
    }

    @NotNull
    public final tr.b<yr.l<String, String, Integer>> Y0() {
        return this.f34544e3;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0066 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[LOOP:2: B:33:0x0081->B:58:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[LOOP:0: B:8:0x001a->B:64:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Y1(xl.y yVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        List<xl.w0> list = yVar.u;
        if (list != null) {
            List<xl.w0> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                for (xl.w0 w0Var : list2) {
                    ArrayList arrayList = this.f34547f1;
                    ArrayList arrayList2 = new ArrayList(zr.q.i(arrayList));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((xl.x0) it.next()).f36168c);
                    }
                    if (!zr.z.p(zr.z.M(arrayList2), w0Var.f36160a)) {
                        Boolean bool = w0Var.f36163d;
                        if (bool != null) {
                            z15 = bool.booleanValue();
                        } else {
                            z15 = false;
                        }
                        if (!z15) {
                            z14 = true;
                            if (!z14) {
                                z10 = true;
                                break;
                            }
                        }
                    }
                    z14 = false;
                    if (!z14) {
                    }
                }
            }
        }
        z10 = false;
        List<xl.s0> list3 = yVar.f36194x;
        if (list3 != null) {
            List<xl.s0> list4 = list3;
            if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                for (xl.s0 s0Var : list4) {
                    ArrayList arrayList3 = this.f34551g1;
                    ArrayList arrayList4 = new ArrayList(zr.q.i(arrayList3));
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        arrayList4.add(((xl.t0) it2.next()).f36117b);
                    }
                    if (!zr.z.p(zr.z.M(arrayList4), s0Var.f36071a)) {
                        Boolean bool2 = s0Var.f36074d;
                        if (bool2 != null) {
                            z13 = bool2.booleanValue();
                        } else {
                            z13 = false;
                        }
                        if (!z13) {
                            z12 = true;
                            if (!z12) {
                                z11 = true;
                                break;
                            }
                        }
                    }
                    z12 = false;
                    if (!z12) {
                    }
                }
            }
        }
        z11 = false;
        if (z10 || z11) {
            return true;
        }
        return false;
    }

    public final void Z() {
        ir.p g4 = this.F.z().g(vq.b.a());
        Intrinsics.checkNotNullExpressionValue(g4, "observeOn(...)");
        or.a.a(or.c.d(g4, or.c.f26909b, new i()), this.f29715i);
    }

    @NotNull
    public final tr.b<an.o1> Z0() {
        return this.I0;
    }

    @NotNull
    public final wq.j<Boolean> Z1() {
        return this.f34636y.a2();
    }

    @NotNull
    public final tr.b<String> a0() {
        return this.f34596p3;
    }

    @NotNull
    public final tr.b<an.o1> a1() {
        return this.f34583n0;
    }

    @NotNull
    public final xl.v0 a2(@NotNull am.f productListBusinessModel) {
        int i10;
        String str;
        Float f10;
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(productListBusinessModel, "productListBusinessModel");
        Integer num = productListBusinessModel.f1259b;
        if (num != null) {
            i10 = num.intValue();
        } else {
            i10 = 0;
        }
        ArrayList b9 = productListBusinessModel.b();
        ArrayList arrayList = new ArrayList(zr.q.i(b9));
        Iterator it = b9.iterator();
        while (it.hasNext()) {
            am.c cVar = (am.c) it.next();
            String str5 = cVar.f1209a;
            String str6 = cVar.f1213e;
            String str7 = cVar.f1212d;
            Float valueOf = Float.valueOf(cVar.f1210b);
            String str8 = cVar.f1214f;
            List<xl.g0> list = cVar.f1220m;
            Boolean valueOf2 = Boolean.valueOf(cVar.f1211c);
            Boolean valueOf3 = Boolean.valueOf(cVar.f1224q);
            List<String> list2 = cVar.f1216i;
            String str9 = cVar.f1215g;
            String str10 = cVar.f1219l;
            Iterator it2 = it;
            String str11 = cVar.h;
            int i11 = i10;
            Float f11 = cVar.f1226s;
            String str12 = cVar.f1227t;
            ArrayList arrayList2 = arrayList;
            String str13 = cVar.f1225r;
            Float f12 = cVar.f1222o;
            Integer num2 = cVar.f1223p;
            List<am.i> list3 = cVar.f1221n;
            if (list3 != null) {
                str2 = str10;
                int size = list3.size();
                str = str12;
                if (size != 0 && size != 1) {
                    f10 = f11;
                    str4 = ag.x.h(((am.i) zr.z.t(list3)).f1270b, "-", ((am.i) zr.z.A(list3)).f1270b);
                } else {
                    f10 = f11;
                    am.i iVar = (am.i) zr.z.v(list3);
                    if (iVar != null) {
                        str4 = iVar.f1270b;
                    } else {
                        str4 = null;
                    }
                    if (str4 == null) {
                        str4 = "";
                    }
                }
                if (str4 != null) {
                    str3 = str4;
                    arrayList2.add(new xl.p(str5, str6, str7, valueOf, str8, list, valueOf2, valueOf3, list2, str9, str2, str11, f10, str, str13, f12, num2, list3, str3, cVar.f1217j));
                    arrayList = arrayList2;
                    it = it2;
                    i10 = i11;
                }
            } else {
                str = str12;
                f10 = f11;
                str2 = str10;
            }
            str3 = "";
            arrayList2.add(new xl.p(str5, str6, str7, valueOf, str8, list, valueOf2, valueOf3, list2, str9, str2, str11, f10, str, str13, f12, num2, list3, str3, cVar.f1217j));
            arrayList = arrayList2;
            it = it2;
            i10 = i11;
        }
        return new xl.v0(i10, productListBusinessModel.f1260c, zr.z.O(arrayList));
    }

    @NotNull
    public final tr.b<RegistrationItem> b1() {
        return this.f34616u0;
    }

    public final boolean c0() {
        return this.L.a0();
    }

    @NotNull
    public final tr.b<an.o1> c1() {
        return this.f34574l0;
    }

    @NotNull
    public final tr.b<an.o1> d0() {
        return this.K0;
    }

    @NotNull
    public final tr.a<List<xl.e0>> d1() {
        return this.f34528b1;
    }

    @NotNull
    public final tr.b<xl.d> e0() {
        return this.N4;
    }

    @NotNull
    public final tr.b<String> e1() {
        return this.f34610s3;
    }

    @NotNull
    public final String f0() {
        boolean z10;
        String str = this.Q4;
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        mk.c cVar = this.D;
        if (z10) {
            this.Q4 = cVar.e();
        }
        String str2 = this.Q4;
        if (str2 == null) {
            return cVar.e();
        }
        return str2;
    }

    @NotNull
    public final tr.b<Pair<String, String>> f1() {
        return this.Y3;
    }

    @Override // com.uniqlo.ja.catalogue.view.widget.SimilarProductHorizontalScrollView.a
    public final void g(@NotNull xl.j1 item) {
        String str;
        String str2;
        String str3;
        double d5;
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(item, "item");
        if (B1()) {
            String str6 = item.f35931a;
            if (str6 == null) {
                return;
            }
            String str7 = item.f35932b;
            if (str7 == null) {
                str7 = "00";
            }
            this.Y3.c(new Pair<>(str6, str7));
            return;
        }
        boolean z10 = !item.f35940k;
        String str8 = item.f35934d;
        String str9 = item.f35933c;
        if (z10) {
            mk.c cVar = this.D;
            String str10 = item.f35931a;
            if (str10 == null) {
                str = "";
            } else {
                str = str10;
            }
            String str11 = item.f35943n;
            if (str9 == null) {
                str2 = "";
            } else {
                str2 = str9;
            }
            if (str8 == null) {
                str3 = "";
            } else {
                str3 = str8;
            }
            cVar.u1(str, str11, str2, str3, null, null, item.f35935e, true);
            if (item.f35935e != null) {
                SalesPriceSummary salesPriceSummary = item.f35944o;
                if (salesPriceSummary != null) {
                    d5 = salesPriceSummary.getPrice();
                } else {
                    d5 = 0.0d;
                }
                hj.j jVar = this.I;
                String str12 = item.f35935e;
                String str13 = item.f35943n;
                Double valueOf = Double.valueOf(d5);
                Double valueOf2 = Double.valueOf(d5);
                if (str10 == null) {
                    str4 = "";
                } else {
                    str4 = str10;
                }
                if (str9 == null) {
                    str5 = "";
                } else {
                    str5 = str9;
                }
                jVar.n(str12, str13, valueOf, valueOf2, null, "product_detail_similar_products", str4, str5);
                return;
            }
            return;
        }
        if (str9 == null) {
            str9 = "";
        }
        if (str8 == null) {
            str8 = "";
        }
        this.D.E2(new gk.k(str9, str8, null, null, item.f35935e));
    }

    @NotNull
    public final String g0() {
        Object[] objArr = new Object[1];
        String str = this.f34557h3;
        if (str != null) {
            objArr[0] = str;
            return a0.f.n(objArr, 1, "%s", "format(...)");
        }
        Intrinsics.k("productId");
        throw null;
    }

    @NotNull
    public final tr.b<an.o1> g1() {
        return this.f34607s0;
    }

    @NotNull
    public final tr.b<String> h0() {
        return this.f34614t3;
    }

    @NotNull
    public final tr.b<an.o1> h1() {
        return this.f34640y3;
    }

    @NotNull
    public final xl.p0 i0() {
        xl.p0 p0Var = this.f34587n4;
        if (p0Var != null) {
            return p0Var;
        }
        Intrinsics.k("nextModelProduct");
        throw null;
    }

    @NotNull
    public final tr.b<an.o1> i1() {
        return this.J2;
    }

    @NotNull
    public final tr.b<Integer> j0() {
        return this.f34601q3;
    }

    @NotNull
    public final tr.b<Integer> j1() {
        return this.f34612t0;
    }

    @NotNull
    public final tr.b<an.o1> k0() {
        return this.f34588o0;
    }

    @NotNull
    public final tr.b<an.o1> k1() {
        return this.f34569k0;
    }

    @NotNull
    public final tr.b<xl.b> l0() {
        return this.f34532c0;
    }

    @NotNull
    public final tr.a<List<xl.t0>> l1() {
        return this.f34538d1;
    }

    @Override // com.uniqlo.ja.catalogue.view.widget.SimilarProductHorizontalScrollView.a
    public final void m(@NotNull xl.j1 product) {
        Intrinsics.checkNotNullParameter(product, "product");
        this.f34637y0.c(product);
    }

    @NotNull
    public final tr.b<an.o1> m0() {
        return this.f34546f0;
    }

    @NotNull
    public final tr.b<an.o1> m1() {
        return this.J0;
    }

    @NotNull
    public final tr.b<an.o1> n0() {
        return this.e0;
    }

    @NotNull
    public final tr.a<List<xl.x0>> n1() {
        return this.f34533c1;
    }

    @Override // vm.j
    public final void o(@NotNull wm.f filterType) {
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        this.D0.c(filterType);
    }

    @NotNull
    public final tr.b<String> o0() {
        return this.f34593p0;
    }

    @NotNull
    public final tr.b<View> o1() {
        return this.S0;
    }

    @NotNull
    public final tr.b<an.o1> p0() {
        return this.S3;
    }

    @NotNull
    public final tr.b<xl.l1> p1() {
        return this.f34629w4;
    }

    @NotNull
    public final tr.b<mm.e> q0() {
        return this.V3;
    }

    @NotNull
    public final tr.b<an.o1> q1() {
        return this.f34598q0;
    }

    @Override // rj.a, androidx.lifecycle.p0
    public final void r() {
        super.r();
        this.f34641y4.d();
    }

    @NotNull
    public final tr.b<xl.f1> r0() {
        return this.X;
    }

    @NotNull
    public final tr.b<an.o1> r1() {
        return this.I2;
    }

    @NotNull
    public final tr.b<Integer> s0() {
        return this.f34527b0;
    }

    @NotNull
    public final tr.a<List<xl.j1>> s1() {
        return this.f34539d2;
    }

    @NotNull
    public final tr.b<an.o1> t0() {
        return this.A3;
    }

    @NotNull
    public final tr.a<List<xl.k>> t1() {
        return this.f34600q2;
    }

    @Override // rj.a
    public final Integer u(@NotNull gk.o failure) {
        Intrinsics.checkNotNullParameter(failure, "failure");
        if (failure.f14844c == o.a.EC_TOKEN_EXPIRED) {
            h1.q qVar = this.V0;
            if (qVar.f15072b != 0) {
                qVar.s(0);
                if (this.W0.f15070b == gm.a.LIKE) {
                    return Integer.valueOf(R.string.text_review_helpful_login_required);
                }
                return Integer.valueOf(R.string.text_review_report_login_required);
            }
        }
        return super.u(failure);
    }

    @NotNull
    public final tr.b<a> u0() {
        return this.f34559i0;
    }

    @NotNull
    public final tr.a<List<xl.r1>> u1() {
        return this.f34604r2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:176:0x0438, code lost:
    
        if (r1 == null) goto L266;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x020f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateStatus() {
        boolean z10;
        String str;
        xl.y0 y0Var;
        boolean z11;
        Map<String, xl.u> map;
        boolean z12;
        xl.u uVar;
        Map<String, xl.u> map2;
        Collection<xl.u> values;
        String str2;
        boolean z13;
        String str3;
        Map<String, xl.u> map3;
        List<xl.g0> list;
        float f10;
        String str4;
        boolean z14;
        h1.n nVar;
        xl.n0 n0Var;
        String str5;
        xl.o0 o0Var;
        xl.o0 o0Var2;
        xl.n0 n0Var2;
        String str6;
        xl.g0 g0Var;
        Boolean bool;
        boolean z15;
        boolean B1;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        xl.q qVar;
        int i10;
        boolean z23;
        boolean z24;
        boolean z25;
        xl.y0 y0Var2;
        boolean z26;
        boolean z27;
        boolean z28;
        boolean z29;
        boolean z30;
        boolean z31;
        boolean z32;
        Object obj;
        String str7;
        xl.o0 o0Var3;
        xl.o0 o0Var4;
        String str8;
        boolean z33;
        boolean z34;
        String str9;
        xl.y0 W0 = W0();
        h1.n nVar2 = this.I3;
        if (W0 != null) {
            z10 = W0.f36222y;
        } else {
            z10 = false;
        }
        nVar2.s(z10);
        Intrinsics.checkNotNullParameter(nVar2, "<this>");
        if (nVar2.f15069b) {
            this.J2.c(an.o1.f1589a);
            hj.a aVar = this.H;
            if (W0 == null) {
                str9 = "";
            } else {
                str9 = this.D3;
            }
            hj.a.b(aVar, "Products", "Display", "LimitedOffer", 0L, str9, null, null, null, null, null, null, null, null, null, 131000);
        }
        boolean B12 = B1();
        h1.n nVar3 = this.f34590o2;
        boolean z35 = true;
        if (B12) {
            boolean z36 = nVar3.f15069b;
            if (W0 != null && W0.f36212n) {
                z33 = true;
            } else {
                z33 = false;
            }
            if (z33 && !W0.f36218t) {
                z34 = true;
            } else {
                z34 = false;
            }
            if (z36 != z34) {
                nVar3.s(z34);
            }
        } else {
            xl.e0 e0Var = this.f34565j1.f15070b;
            if (e0Var != null) {
                nVar3.s(e0Var.h);
            }
        }
        h1.n nVar4 = this.H3;
        h1.n nVar5 = this.f34613t2;
        h1.n nVar6 = this.G1;
        h1.n nVar7 = this.Z2;
        h1.n nVar8 = this.Y2;
        h1.n nVar9 = this.W2;
        h1.n nVar10 = this.f34525a3;
        h1.o<gk.r> oVar = this.f34585n2;
        h1.l lVar = this.f34581m2;
        h1.o<Integer> oVar2 = this.f34553g3;
        if (W0 == null) {
            str = "";
            y0Var = W0;
            this.F3 = false;
            nVar6.s(false);
            lVar.clear();
            oVar2.s(null);
            oVar.s(gk.r.OUT_OF_STOCK);
            this.f34618u2.clear();
            this.Y0.s(false);
            nVar10.s(false);
            nVar9.s(false);
            nVar8.s(false);
            nVar7.s(false);
            nVar5.s(false);
            nVar4.s(false);
            this.A2.s(false);
            this.B2.s(false);
        } else {
            this.F3 = true;
            this.D3 = W0.f36202c;
            this.E3 = W0.f36204e;
            double d5 = W0.f36205f;
            this.C1.s((float) d5);
            Float f11 = W0.u;
            if (f11 != null) {
                f10 = f11.floatValue();
            } else {
                f10 = 0.0f;
            }
            this.H1.s(f10);
            this.I1.s(W0.f36219v);
            this.J0.c(an.o1.f1589a);
            xl.y yVar = this.f34605r3;
            if (yVar != null) {
                str4 = yVar.I;
            } else {
                str4 = null;
            }
            if (str4 != null && str4.length() != 0) {
                z14 = false;
            } else {
                z14 = true;
            }
            h1.o<String> oVar3 = this.M1;
            if (!z14) {
                xl.y yVar2 = this.f34605r3;
                if (yVar2 != null) {
                    str8 = yVar2.I;
                } else {
                    str8 = null;
                }
                oVar3.s(str8);
                nVar = nVar6;
            } else {
                xl.y yVar3 = this.f34605r3;
                nVar = nVar6;
                if (yVar3 != null) {
                    n0Var = yVar3.K;
                } else {
                    n0Var = null;
                }
                if (n0Var != null) {
                    if (yVar3 != null) {
                        n0Var2 = yVar3.K;
                    } else {
                        n0Var2 = null;
                    }
                    Intrinsics.c(n0Var2);
                    oVar3.s(n0Var2.f36013b);
                    hj.a.b(this.H, "Products", "Display", "KingPromotion", 0L, this.D3, null, null, null, null, null, null, null, null, null, 131000);
                } else {
                    if (yVar3 != null && (o0Var2 = yVar3.J) != null) {
                        str5 = o0Var2.f36015a;
                    } else {
                        str5 = null;
                    }
                    if (lj.o0.f(str5)) {
                        xl.y yVar4 = this.f34605r3;
                        if (yVar4 != null) {
                            o0Var = yVar4.J;
                        } else {
                            o0Var = null;
                        }
                        Intrinsics.c(o0Var);
                        oVar3.s(o0Var.f36017c);
                    } else {
                        oVar3.s("");
                    }
                }
            }
            h1.l lVar2 = this.f34576l2;
            lVar2.clear();
            lVar2.addAll(W0.f36207i);
            xl.y yVar5 = this.f34605r3;
            if (yVar5 != null && (o0Var4 = yVar5.J) != null) {
                str6 = o0Var4.f36015a;
            } else {
                str6 = null;
            }
            boolean f12 = lj.o0.f(str6);
            h1.n nVar11 = this.Z1;
            if (f12) {
                xl.y yVar6 = this.f34605r3;
                if (yVar6 != null && (o0Var3 = yVar6.J) != null) {
                    str7 = o0Var3.f36017c;
                } else {
                    str7 = null;
                }
                if (lj.o0.f(str7)) {
                    nVar11.s(true);
                    if (lVar2 == null) {
                        Iterator<T> it = lVar2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                obj = it.next();
                                if (((xl.g0) obj).a()) {
                                    break;
                                }
                            } else {
                                obj = null;
                                break;
                            }
                        }
                        g0Var = (xl.g0) obj;
                    } else {
                        g0Var = null;
                    }
                    if (g0Var != null) {
                        if (!(lVar2 instanceof Collection) || !lVar2.isEmpty()) {
                            Iterator it2 = lVar2.iterator();
                            while (it2.hasNext()) {
                                Iterator it3 = it2;
                                if (Intrinsics.a(((xl.g0) it2.next()).f35883b, "multibuy")) {
                                    z32 = true;
                                    break;
                                }
                                it2 = it3;
                            }
                        }
                        z32 = false;
                        h1.n nVar12 = this.Y1;
                        if (z32 && lVar2.size() == 1) {
                            nVar12.s(true);
                        } else {
                            nVar12.s(false);
                        }
                    }
                    h1.n nVar13 = this.E1;
                    bool = W0.f36217s;
                    if (bool == null) {
                        z15 = bool.booleanValue();
                    } else {
                        z15 = false;
                    }
                    nVar13.s(z15);
                    nVar5.s(W0.f36223z);
                    B1 = B1();
                    h1.n nVar14 = this.f34535c3;
                    boolean z37 = W0.f36210l;
                    gk.r rVar = W0.f36216r;
                    str = "";
                    String str10 = W0.f36220w;
                    if (!B1) {
                        if (!W0.d()) {
                            if (str10 != null && str10.length() != 0) {
                                z31 = false;
                            } else {
                                z31 = true;
                            }
                            if (z31 && z37) {
                                z29 = true;
                                nVar10.s(z29);
                                if (str10 == null) {
                                    z30 = true;
                                } else {
                                    z30 = false;
                                }
                                nVar14.s(z30);
                            }
                        }
                        z29 = false;
                        nVar10.s(z29);
                        if (str10 == null) {
                        }
                        nVar14.s(z30);
                    } else {
                        if (!W0.d()) {
                            if (rVar == gk.r.PRE_ORDER) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            if (!z19) {
                                z16 = true;
                                nVar10.s(z16);
                                if (rVar != gk.r.PRE_ORDER) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                if (!z17 && str10 != null) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                                nVar14.s(z18);
                            }
                        }
                        z16 = false;
                        nVar10.s(z16);
                        if (rVar != gk.r.PRE_ORDER) {
                        }
                        if (!z17) {
                        }
                        z18 = false;
                        nVar14.s(z18);
                    }
                    this.f34595p2.s(str10);
                    this.T = W0.b();
                    a.C0488a c0488a = vt.a.f33658a;
                    c0488a.a(ag.x.f("skuItem.currentMaxQuantity : ", W0.b()), new Object[0]);
                    if (W0.b() == 0 && rVar != gk.r.OUT_OF_STOCK) {
                        z20 = false;
                    } else {
                        z20 = true;
                    }
                    if (z20) {
                        lVar.clear();
                        boolean z38 = W0.f36211m;
                        if (z38 && z37) {
                            z25 = true;
                        } else {
                            z25 = false;
                        }
                        if (z25) {
                            Integer num = oVar2.f15070b;
                            if (num == null) {
                                num = 1;
                            }
                            int j10 = fe.b.j(num.intValue(), 1, this.T);
                            y0Var2 = W0;
                            lVar.addAll(zr.z.M(new IntRange(1, this.T)));
                            oVar2.s(Integer.valueOf(j10));
                        } else {
                            y0Var2 = W0;
                            oVar2.s(null);
                        }
                        oVar.s(rVar);
                        if (z38 && z37) {
                            z26 = true;
                        } else {
                            z26 = false;
                        }
                        if (z26) {
                            if (d5 == 0.0d) {
                                z28 = true;
                            } else {
                                z28 = false;
                            }
                            if (!z28) {
                                z27 = true;
                                nVar9.s(z27);
                                nVar7.s(false);
                                nVar8.s(false);
                                y0Var = y0Var2;
                            }
                        }
                        z27 = false;
                        nVar9.s(z27);
                        nVar7.s(false);
                        nVar8.s(false);
                        y0Var = y0Var2;
                    } else {
                        lVar.clear();
                        oVar2.s(null);
                        oVar.s(gk.r.OUT_OF_STOCK);
                        nVar9.s(false);
                        h1.n nVar15 = this.X2;
                        boolean b9 = lj.g.b(nVar15);
                        y0Var = W0;
                        boolean z39 = y0Var.f36213o;
                        if (b9 && z39 && !y0Var.d()) {
                            if (d5 == 0.0d) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (!z22) {
                                z21 = true;
                                c0488a.a("updateStatus() called bisEnable " + z21 + " isPdpBisConfigEnabled " + lj.g.b(nVar15) + ", backInStockAvailable " + z39 + ", isComingSoon " + y0Var.d(), new Object[0]);
                                nVar7.s(z21);
                                nVar8.s(z21);
                            }
                        }
                        z21 = false;
                        c0488a.a("updateStatus() called bisEnable " + z21 + " isPdpBisConfigEnabled " + lj.g.b(nVar15) + ", backInStockAvailable " + z39 + ", isComingSoon " + y0Var.d(), new Object[0]);
                        nVar7.s(z21);
                        nVar8.s(z21);
                    }
                    qVar = y0Var.f36214p;
                    if (qVar == null) {
                        i10 = qVar.f36040a;
                    } else {
                        i10 = 0;
                    }
                    if (i10 <= 0) {
                        z23 = true;
                    } else {
                        z23 = false;
                    }
                    String str11 = y0Var.f36221x;
                    if (!z23 && lj.o0.f(str11)) {
                        z24 = true;
                    } else {
                        z24 = false;
                    }
                    nVar.s(z24);
                    this.F1.s(str11);
                    z35 = true;
                    nVar4.s(true);
                }
            }
            nVar11.s(false);
            if (lVar2 == null) {
            }
            if (g0Var != null) {
            }
            h1.n nVar132 = this.E1;
            bool = W0.f36217s;
            if (bool == null) {
            }
            nVar132.s(z15);
            nVar5.s(W0.f36223z);
            B1 = B1();
            h1.n nVar142 = this.f34535c3;
            boolean z372 = W0.f36210l;
            gk.r rVar2 = W0.f36216r;
            str = "";
            String str102 = W0.f36220w;
            if (!B1) {
            }
            this.f34595p2.s(str102);
            this.T = W0.b();
            a.C0488a c0488a2 = vt.a.f33658a;
            c0488a2.a(ag.x.f("skuItem.currentMaxQuantity : ", W0.b()), new Object[0]);
            if (W0.b() == 0) {
            }
            z20 = true;
            if (z20) {
            }
            qVar = y0Var.f36214p;
            if (qVar == null) {
            }
            if (i10 <= 0) {
            }
            String str112 = y0Var.f36221x;
            if (!z23) {
            }
            z24 = false;
            nVar.s(z24);
            this.F1.s(str112);
            z35 = true;
            nVar4.s(true);
        }
        O();
        xl.y0 W02 = W0();
        if (W02 != null && (list = W02.f36207i) != null) {
            List<xl.g0> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it4 = list2.iterator();
                while (it4.hasNext()) {
                    if (Intrinsics.a(((xl.g0) it4.next()).f35883b, wl.a0.ONLINE_ONLY.getValue())) {
                        z11 = z35;
                        break;
                    }
                }
            }
        }
        z11 = false;
        this.f34633x2.s(z11);
        xl.y yVar7 = this.f34605r3;
        if (yVar7 != null) {
            map = yVar7.D;
        } else {
            map = null;
        }
        if (map != null && !map.isEmpty()) {
            z12 = false;
        } else {
            z12 = z35;
        }
        if (z12) {
            return;
        }
        xl.y0 W03 = W0();
        if (W03 != null && (str3 = W03.f36203d) != null) {
            xl.y yVar8 = this.f34605r3;
            if (yVar8 != null && (map3 = yVar8.D) != null) {
                uVar = map3.get(str3);
            } else {
                uVar = null;
            }
        }
        xl.y yVar9 = this.f34605r3;
        if (yVar9 != null && (map2 = yVar9.D) != null && (values = map2.values()) != null) {
            uVar = (xl.u) zr.z.u(values);
        } else {
            uVar = null;
        }
        this.f34626w1.s(uVar);
        Integer num2 = this.f34577l3;
        h1.l lVar3 = this.f34608s1;
        if (num2 != null && uVar != null) {
            if (y0Var != null && (y0Var.b() == 0 || y0Var.f36216r == gk.r.OUT_OF_STOCK)) {
                z13 = z35;
            } else {
                z13 = false;
            }
            if (z13) {
                lj.i0.a(lVar3, uVar.f36138e);
                F1(this.f34617u1);
                return;
            }
        }
        gk.r rVar3 = oVar.f15070b;
        if (rVar3 == null || rVar3.isAvailable()) {
            z35 = false;
        }
        h1.l lVar4 = this.t1;
        if (z35) {
            lVar3.clear();
            lVar4.clear();
            xl.y yVar10 = this.f34605r3;
            if (yVar10 != null) {
                str2 = (String) yVar10.T.getValue();
            } else {
                str2 = null;
            }
            String name = str;
            Intrinsics.checkNotNullParameter(name, "name");
            if (str2 == null) {
                str2 = name;
            }
            this.f34632x1.s(new xl.v(0, name, "", new xl.w(str2, 0.0f, null), zr.b0.f39229a));
            this.f34638y1.s(null);
            this.f34644z1.s(null);
            return;
        }
        if (uVar == null) {
            lj.i0.a(lVar3, zr.b0.f39229a);
            lVar4.clear();
        } else {
            lj.i0.a(lVar3, uVar.f36138e);
            F1(0);
        }
    }

    @NotNull
    public final tr.b<Boolean> v0() {
        return this.f34621v0;
    }

    @NotNull
    public final tr.a<Pair<xl.d1, xl.d1>> v1() {
        return this.f34609s2;
    }

    @NotNull
    public final tr.b<String> w0() {
        return this.f34522a0;
    }

    @NotNull
    public final String w1() {
        List<String> list;
        String z10;
        xl.y yVar = this.f34605r3;
        if (yVar == null || (list = yVar.f36181j) == null || (z10 = zr.z.z(list, null, null, null, null, 63)) == null) {
            return "";
        }
        return z10;
    }

    @NotNull
    public final tr.b<xl.m0> x0() {
        return this.f34631x0;
    }

    @NotNull
    public final tr.b<an.o1> x1() {
        return this.L2;
    }

    @NotNull
    public final tr.b<an.o1> y0() {
        return this.F0;
    }

    @NotNull
    public final tr.b<xl.v0> y1() {
        return this.M3;
    }

    @NotNull
    public final tr.b<an.o1> z0() {
        return this.g0;
    }

    @NotNull
    public final tr.b<an.o1> z1() {
        return this.K2;
    }
}
