package androidx.media3.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.media3.common.a;
import androidx.media3.common.o;
import androidx.media3.common.p;
import androidx.media3.common.t;
import androidx.media3.common.u;
import androidx.media3.common.v;
import androidx.media3.common.w;
import androidx.media3.common.x;
import androidx.media3.ui.c;
import androidx.media3.ui.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.stetho.server.http.HttpStatus;
import com.facebook.stetho.websocket.CloseCodes;
import com.uniqlo.sg.catalogue.R;
import d2.y;
import f4.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import xd.n0;
import xd.t;

/* compiled from: PlayerControlView.java */
/* loaded from: classes.dex */
public final class c extends FrameLayout {
    public static final float[] F0;
    public final TextView A;
    public boolean[] A0;
    public final ImageView B;
    public final long[] B0;
    public final ImageView C;
    public final boolean[] C0;
    public final View D;
    public long D0;
    public final ImageView E;
    public boolean E0;
    public final ImageView F;
    public final ImageView G;
    public final View H;
    public final View I;
    public final View J;
    public final TextView K;
    public final TextView L;
    public final androidx.media3.ui.e M;
    public final StringBuilder N;
    public final Formatter O;
    public final t.b P;
    public final t.c Q;
    public final n1.g R;
    public final Drawable S;
    public final Drawable T;
    public final Drawable U;
    public final String V;
    public final String W;

    /* renamed from: a, reason: collision with root package name */
    public final q f5322a;

    /* renamed from: a0, reason: collision with root package name */
    public final String f5323a0;

    /* renamed from: b, reason: collision with root package name */
    public final Resources f5324b;

    /* renamed from: b0, reason: collision with root package name */
    public final Drawable f5325b0;

    /* renamed from: c, reason: collision with root package name */
    public final b f5326c;

    /* renamed from: c0, reason: collision with root package name */
    public final Drawable f5327c0;

    /* renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArrayList<l> f5328d;

    /* renamed from: d0, reason: collision with root package name */
    public final float f5329d0;

    /* renamed from: e, reason: collision with root package name */
    public final RecyclerView f5330e;
    public final float e0;

    /* renamed from: f, reason: collision with root package name */
    public final g f5331f;

    /* renamed from: f0, reason: collision with root package name */
    public final String f5332f0;
    public final String g0;

    /* renamed from: h0, reason: collision with root package name */
    public final Drawable f5333h0;

    /* renamed from: i, reason: collision with root package name */
    public final d f5334i;

    /* renamed from: i0, reason: collision with root package name */
    public final Drawable f5335i0;

    /* renamed from: j0, reason: collision with root package name */
    public final String f5336j0;

    /* renamed from: k0, reason: collision with root package name */
    public final String f5337k0;

    /* renamed from: l0, reason: collision with root package name */
    public final Drawable f5338l0;

    /* renamed from: m0, reason: collision with root package name */
    public final Drawable f5339m0;

    /* renamed from: n0, reason: collision with root package name */
    public final String f5340n0;

    /* renamed from: o0, reason: collision with root package name */
    public final String f5341o0;

    /* renamed from: p, reason: collision with root package name */
    public final i f5342p;

    /* renamed from: p0, reason: collision with root package name */
    public p f5343p0;

    /* renamed from: q, reason: collision with root package name */
    public final a f5344q;

    /* renamed from: q0, reason: collision with root package name */
    public InterfaceC0053c f5345q0;

    /* renamed from: r, reason: collision with root package name */
    public final f4.c f5346r;

    /* renamed from: r0, reason: collision with root package name */
    public boolean f5347r0;

    /* renamed from: s, reason: collision with root package name */
    public final PopupWindow f5348s;

    /* renamed from: s0, reason: collision with root package name */
    public boolean f5349s0;

    /* renamed from: t, reason: collision with root package name */
    public final int f5350t;

    /* renamed from: t0, reason: collision with root package name */
    public boolean f5351t0;
    public final View u;

    /* renamed from: u0, reason: collision with root package name */
    public boolean f5352u0;

    /* renamed from: v, reason: collision with root package name */
    public final View f5353v;

    /* renamed from: v0, reason: collision with root package name */
    public boolean f5354v0;

    /* renamed from: w, reason: collision with root package name */
    public final View f5355w;

    /* renamed from: w0, reason: collision with root package name */
    public int f5356w0;

    /* renamed from: x, reason: collision with root package name */
    public final View f5357x;

    /* renamed from: x0, reason: collision with root package name */
    public int f5358x0;

    /* renamed from: y, reason: collision with root package name */
    public final View f5359y;

    /* renamed from: y0, reason: collision with root package name */
    public int f5360y0;

    /* renamed from: z, reason: collision with root package name */
    public final TextView f5361z;

    /* renamed from: z0, reason: collision with root package name */
    public long[] f5362z0;

    /* compiled from: PlayerControlView.java */
    /* loaded from: classes.dex */
    public final class a extends k {
        public a() {
            super();
        }

        @Override // androidx.media3.ui.c.k
        public final void D(h hVar) {
            int i10;
            hVar.u.setText(R.string.exo_track_selection_auto);
            p pVar = c.this.f5343p0;
            pVar.getClass();
            int i11 = 0;
            if (F(pVar.S())) {
                i10 = 4;
            } else {
                i10 = 0;
            }
            hVar.f5377v.setVisibility(i10);
            hVar.f5531a.setOnClickListener(new f4.g(this, i11));
        }

        @Override // androidx.media3.ui.c.k
        public final void E(String str) {
            c.this.f5331f.f5374e[1] = str;
        }

        public final boolean F(w wVar) {
            for (int i10 = 0; i10 < this.f5382d.size(); i10++) {
                if (wVar.G.containsKey(this.f5382d.get(i10).f5379a.f4317b)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: PlayerControlView.java */
    /* loaded from: classes.dex */
    public final class b implements p.c, e.a, View.OnClickListener, PopupWindow.OnDismissListener {
        public b() {
        }

        @Override // androidx.media3.ui.e.a
        public final void G(long j10) {
            c cVar = c.this;
            TextView textView = cVar.L;
            if (textView != null) {
                textView.setText(y.z(cVar.N, cVar.O, j10));
            }
        }

        @Override // androidx.media3.ui.e.a
        public final void N(long j10) {
            c cVar = c.this;
            cVar.f5354v0 = true;
            TextView textView = cVar.L;
            if (textView != null) {
                textView.setText(y.z(cVar.N, cVar.O, j10));
            }
            cVar.f5322a.f();
        }

        @Override // androidx.media3.ui.e.a
        public final void Q(long j10, boolean z10) {
            p pVar;
            c cVar = c.this;
            int i10 = 0;
            cVar.f5354v0 = false;
            if (!z10 && (pVar = cVar.f5343p0) != null) {
                if (cVar.f5352u0) {
                    if (pVar.H(17) && pVar.H(10)) {
                        t P = pVar.P();
                        int o10 = P.o();
                        while (true) {
                            long U = y.U(P.m(i10, cVar.Q).f4233v);
                            if (j10 < U) {
                                break;
                            }
                            if (i10 == o10 - 1) {
                                j10 = U;
                                break;
                            } else {
                                j10 -= U;
                                i10++;
                            }
                        }
                        pVar.i(i10, j10);
                    }
                } else if (pVar.H(5)) {
                    pVar.t(j10);
                }
                cVar.p();
            }
            cVar.f5322a.g();
        }

        /* JADX WARN: Removed duplicated region for block: B:65:0x00ac A[LOOP:0: B:55:0x008d->B:65:0x00ac, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:66:0x00aa A[SYNTHETIC] */
        @Override // android.view.View.OnClickListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void onClick(View view) {
            boolean z10;
            c cVar = c.this;
            p pVar = cVar.f5343p0;
            if (pVar == null) {
                return;
            }
            q qVar = cVar.f5322a;
            qVar.g();
            if (cVar.f5353v == view) {
                if (pVar.H(9)) {
                    pVar.U();
                    return;
                }
                return;
            }
            if (cVar.u == view) {
                if (pVar.H(7)) {
                    pVar.u();
                    return;
                }
                return;
            }
            if (cVar.f5357x == view) {
                if (pVar.z() != 4 && pVar.H(12)) {
                    pVar.V();
                    return;
                }
                return;
            }
            if (cVar.f5359y == view) {
                if (pVar.H(11)) {
                    pVar.X();
                    return;
                }
                return;
            }
            if (cVar.f5355w == view) {
                int z11 = pVar.z();
                if (z11 != 1 && z11 != 4 && pVar.j()) {
                    if (pVar.H(1)) {
                        pVar.b();
                        return;
                    }
                    return;
                }
                c.e(pVar);
                return;
            }
            if (cVar.B == view) {
                if (pVar.H(15)) {
                    int O = pVar.O();
                    int i10 = cVar.f5360y0;
                    int i11 = 1;
                    while (true) {
                        if (i11 > 2) {
                            break;
                        }
                        int i12 = (O + i11) % 3;
                        if (i12 != 0) {
                            if (i12 != 1) {
                                z10 = false;
                            }
                            if (!z10) {
                                O = i12;
                                break;
                            }
                            i11++;
                        }
                        z10 = true;
                        if (!z10) {
                        }
                    }
                    pVar.I(O);
                    return;
                }
                return;
            }
            if (cVar.C == view) {
                if (pVar.H(14)) {
                    pVar.k(!pVar.R());
                    return;
                }
                return;
            }
            View view2 = cVar.H;
            if (view2 == view) {
                qVar.f();
                cVar.f(cVar.f5331f, view2);
                return;
            }
            View view3 = cVar.I;
            if (view3 == view) {
                qVar.f();
                cVar.f(cVar.f5334i, view3);
                return;
            }
            View view4 = cVar.J;
            if (view4 == view) {
                qVar.f();
                cVar.f(cVar.f5344q, view4);
                return;
            }
            ImageView imageView = cVar.E;
            if (imageView == view) {
                qVar.f();
                cVar.f(cVar.f5342p, imageView);
            }
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public final void onDismiss() {
            c cVar = c.this;
            if (cVar.E0) {
                cVar.f5322a.g();
            }
        }

        @Override // androidx.media3.common.p.c
        public final void z(p.b bVar) {
            boolean a10 = bVar.a(4, 5, 13);
            c cVar = c.this;
            if (a10) {
                cVar.n();
            }
            if (bVar.a(4, 5, 7, 13)) {
                cVar.p();
            }
            if (bVar.a(8, 13)) {
                cVar.q();
            }
            if (bVar.a(9, 13)) {
                cVar.s();
            }
            if (bVar.a(8, 9, 11, 0, 16, 17, 13)) {
                cVar.m();
            }
            if (bVar.a(11, 0, 13)) {
                cVar.t();
            }
            if (bVar.a(12, 13)) {
                cVar.o();
            }
            if (bVar.a(2, 13)) {
                cVar.u();
            }
        }
    }

    /* compiled from: PlayerControlView.java */
    @Deprecated
    /* renamed from: androidx.media3.ui.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0053c {
    }

    /* compiled from: PlayerControlView.java */
    /* loaded from: classes.dex */
    public final class d extends RecyclerView.f<h> {

        /* renamed from: d, reason: collision with root package name */
        public final String[] f5365d;

        /* renamed from: e, reason: collision with root package name */
        public final float[] f5366e;

        /* renamed from: f, reason: collision with root package name */
        public int f5367f;

        public d(String[] strArr, float[] fArr) {
            this.f5365d = strArr;
            this.f5366e = fArr;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final int m() {
            return this.f5365d.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final void s(h hVar, final int i10) {
            h hVar2 = hVar;
            String[] strArr = this.f5365d;
            if (i10 < strArr.length) {
                hVar2.u.setText(strArr[i10]);
            }
            int i11 = this.f5367f;
            View view = hVar2.f5377v;
            View view2 = hVar2.f5531a;
            if (i10 == i11) {
                view2.setSelected(true);
                view.setVisibility(0);
            } else {
                view2.setSelected(false);
                view.setVisibility(4);
            }
            view2.setOnClickListener(new View.OnClickListener() { // from class: f4.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    c.d dVar = c.d.this;
                    int i12 = dVar.f5367f;
                    int i13 = i10;
                    androidx.media3.ui.c cVar = androidx.media3.ui.c.this;
                    if (i13 != i12) {
                        cVar.setPlaybackSpeed(dVar.f5366e[i13]);
                    }
                    cVar.f5348s.dismiss();
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final RecyclerView.d0 u(RecyclerView recyclerView, int i10) {
            return new h(LayoutInflater.from(c.this.getContext()).inflate(R.layout.exo_styled_sub_settings_list_item, (ViewGroup) recyclerView, false));
        }
    }

    /* compiled from: PlayerControlView.java */
    /* loaded from: classes.dex */
    public interface e {
    }

    /* compiled from: PlayerControlView.java */
    /* loaded from: classes.dex */
    public final class f extends RecyclerView.d0 {

        /* renamed from: y, reason: collision with root package name */
        public static final /* synthetic */ int f5369y = 0;
        public final TextView u;

        /* renamed from: v, reason: collision with root package name */
        public final TextView f5370v;

        /* renamed from: w, reason: collision with root package name */
        public final ImageView f5371w;

        public f(View view) {
            super(view);
            int i10 = 1;
            if (y.f11361a < 26) {
                view.setFocusable(true);
            }
            this.u = (TextView) view.findViewById(R.id.exo_main_text);
            this.f5370v = (TextView) view.findViewById(R.id.exo_sub_text);
            this.f5371w = (ImageView) view.findViewById(R.id.exo_icon);
            view.setOnClickListener(new f4.d(this, i10));
        }
    }

    /* compiled from: PlayerControlView.java */
    /* loaded from: classes.dex */
    public class g extends RecyclerView.f<f> {

        /* renamed from: d, reason: collision with root package name */
        public final String[] f5373d;

        /* renamed from: e, reason: collision with root package name */
        public final String[] f5374e;

        /* renamed from: f, reason: collision with root package name */
        public final Drawable[] f5375f;

        public g(String[] strArr, Drawable[] drawableArr) {
            this.f5373d = strArr;
            this.f5374e = new String[strArr.length];
            this.f5375f = drawableArr;
        }

        public final boolean C(int i10) {
            c cVar = c.this;
            p pVar = cVar.f5343p0;
            if (pVar == null) {
                return false;
            }
            if (i10 != 0) {
                if (i10 != 1) {
                    return true;
                }
                if (!pVar.H(30) || !cVar.f5343p0.H(29)) {
                    return false;
                }
                return true;
            }
            return pVar.H(13);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final int m() {
            return this.f5373d.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final long n(int i10) {
            return i10;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final void s(f fVar, int i10) {
            f fVar2 = fVar;
            boolean C = C(i10);
            View view = fVar2.f5531a;
            if (C) {
                view.setLayoutParams(new RecyclerView.o(-1, -2));
            } else {
                view.setLayoutParams(new RecyclerView.o(0, 0));
            }
            fVar2.u.setText(this.f5373d[i10]);
            String str = this.f5374e[i10];
            TextView textView = fVar2.f5370v;
            if (str == null) {
                textView.setVisibility(8);
            } else {
                textView.setText(str);
            }
            Drawable drawable = this.f5375f[i10];
            ImageView imageView = fVar2.f5371w;
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setImageDrawable(drawable);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final RecyclerView.d0 u(RecyclerView recyclerView, int i10) {
            c cVar = c.this;
            return new f(LayoutInflater.from(cVar.getContext()).inflate(R.layout.exo_styled_settings_list_item, (ViewGroup) recyclerView, false));
        }
    }

    /* compiled from: PlayerControlView.java */
    /* loaded from: classes.dex */
    public static class h extends RecyclerView.d0 {
        public final TextView u;

        /* renamed from: v, reason: collision with root package name */
        public final View f5377v;

        public h(View view) {
            super(view);
            if (y.f11361a < 26) {
                view.setFocusable(true);
            }
            this.u = (TextView) view.findViewById(R.id.exo_text);
            this.f5377v = view.findViewById(R.id.exo_check);
        }
    }

    /* compiled from: PlayerControlView.java */
    /* loaded from: classes.dex */
    public static final class j {

        /* renamed from: a, reason: collision with root package name */
        public final x.a f5379a;

        /* renamed from: b, reason: collision with root package name */
        public final int f5380b;

        /* renamed from: c, reason: collision with root package name */
        public final String f5381c;

        public j(x xVar, int i10, int i11, String str) {
            this.f5379a = xVar.f4311a.get(i10);
            this.f5380b = i11;
            this.f5381c = str;
        }
    }

    /* compiled from: PlayerControlView.java */
    /* loaded from: classes.dex */
    public abstract class k extends RecyclerView.f<h> {

        /* renamed from: d, reason: collision with root package name */
        public List<j> f5382d = new ArrayList();

        public k() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        /* renamed from: C */
        public void s(h hVar, int i10) {
            final p pVar = c.this.f5343p0;
            if (pVar == null) {
                return;
            }
            if (i10 == 0) {
                D(hVar);
                return;
            }
            boolean z10 = true;
            final j jVar = this.f5382d.get(i10 - 1);
            final u uVar = jVar.f5379a.f4317b;
            int i11 = 0;
            if (pVar.S().G.get(uVar) == null || !jVar.f5379a.f4320e[jVar.f5380b]) {
                z10 = false;
            }
            hVar.u.setText(jVar.f5381c);
            if (!z10) {
                i11 = 4;
            }
            hVar.f5377v.setVisibility(i11);
            hVar.f5531a.setOnClickListener(new View.OnClickListener() { // from class: f4.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    c.k kVar = c.k.this;
                    kVar.getClass();
                    androidx.media3.common.p pVar2 = pVar;
                    if (pVar2.H(29)) {
                        w.a a10 = pVar2.S().a();
                        c.j jVar2 = jVar;
                        pVar2.J(a10.f(new v(uVar, xd.t.w(Integer.valueOf(jVar2.f5380b)))).g(jVar2.f5379a.f4317b.f4242c).a());
                        kVar.E(jVar2.f5381c);
                        androidx.media3.ui.c.this.f5348s.dismiss();
                    }
                }
            });
        }

        public abstract void D(h hVar);

        public abstract void E(String str);

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final int m() {
            if (this.f5382d.isEmpty()) {
                return 0;
            }
            return this.f5382d.size() + 1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final RecyclerView.d0 u(RecyclerView recyclerView, int i10) {
            return new h(LayoutInflater.from(c.this.getContext()).inflate(R.layout.exo_styled_sub_settings_list_item, (ViewGroup) recyclerView, false));
        }
    }

    /* compiled from: PlayerControlView.java */
    @Deprecated
    /* loaded from: classes.dex */
    public interface l {
        void G(int i10);
    }

    static {
        a2.l.a("media3.ui");
        F0 = new float[]{0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, null, 0);
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        b bVar;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        Typeface a10;
        TextView textView;
        TextView textView2;
        ImageView imageView;
        boolean z22;
        this.f5356w0 = 5000;
        this.f5360y0 = 0;
        this.f5358x0 = HttpStatus.HTTP_OK;
        int i10 = R.layout.exo_player_control_view;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, mp.t.f23588y, 0, 0);
            try {
                i10 = obtainStyledAttributes.getResourceId(6, R.layout.exo_player_control_view);
                this.f5356w0 = obtainStyledAttributes.getInt(21, this.f5356w0);
                this.f5360y0 = obtainStyledAttributes.getInt(9, this.f5360y0);
                boolean z23 = obtainStyledAttributes.getBoolean(18, true);
                boolean z24 = obtainStyledAttributes.getBoolean(15, true);
                boolean z25 = obtainStyledAttributes.getBoolean(17, true);
                boolean z26 = obtainStyledAttributes.getBoolean(16, true);
                boolean z27 = obtainStyledAttributes.getBoolean(19, false);
                boolean z28 = obtainStyledAttributes.getBoolean(20, false);
                boolean z29 = obtainStyledAttributes.getBoolean(22, false);
                setTimeBarMinUpdateInterval(obtainStyledAttributes.getInt(23, this.f5358x0));
                boolean z30 = obtainStyledAttributes.getBoolean(2, true);
                obtainStyledAttributes.recycle();
                z11 = z23;
                z15 = z28;
                z14 = z26;
                z17 = z29;
                z12 = z24;
                z16 = z27;
                z13 = z25;
                z10 = z30;
            } catch (Throwable th2) {
                obtainStyledAttributes.recycle();
                throw th2;
            }
        } else {
            z10 = true;
            z11 = true;
            z12 = true;
            z13 = true;
            z14 = true;
            z15 = false;
            z16 = false;
            z17 = false;
        }
        LayoutInflater.from(context).inflate(i10, this);
        setDescendantFocusability(262144);
        b bVar2 = new b();
        this.f5326c = bVar2;
        this.f5328d = new CopyOnWriteArrayList<>();
        this.P = new t.b();
        this.Q = new t.c();
        StringBuilder sb2 = new StringBuilder();
        this.N = sb2;
        this.O = new Formatter(sb2, Locale.getDefault());
        this.f5362z0 = new long[0];
        this.A0 = new boolean[0];
        this.B0 = new long[0];
        this.C0 = new boolean[0];
        this.R = new n1.g(this, 3);
        this.K = (TextView) findViewById(R.id.exo_duration);
        this.L = (TextView) findViewById(R.id.exo_position);
        ImageView imageView2 = (ImageView) findViewById(R.id.exo_subtitle);
        this.E = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(bVar2);
        }
        ImageView imageView3 = (ImageView) findViewById(R.id.exo_fullscreen);
        this.F = imageView3;
        f4.d dVar = new f4.d(this, 0);
        if (imageView3 != null) {
            imageView3.setVisibility(8);
            imageView3.setOnClickListener(dVar);
        }
        ImageView imageView4 = (ImageView) findViewById(R.id.exo_minimal_fullscreen);
        this.G = imageView4;
        f4.e eVar = new f4.e(this, 0);
        if (imageView4 != null) {
            imageView4.setVisibility(8);
            imageView4.setOnClickListener(eVar);
        }
        View findViewById = findViewById(R.id.exo_settings);
        this.H = findViewById;
        if (findViewById != null) {
            findViewById.setOnClickListener(bVar2);
        }
        View findViewById2 = findViewById(R.id.exo_playback_speed);
        this.I = findViewById2;
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(bVar2);
        }
        View findViewById3 = findViewById(R.id.exo_audio_track);
        this.J = findViewById3;
        if (findViewById3 != null) {
            findViewById3.setOnClickListener(bVar2);
        }
        androidx.media3.ui.e eVar2 = (androidx.media3.ui.e) findViewById(R.id.exo_progress);
        View findViewById4 = findViewById(R.id.exo_progress_placeholder);
        if (eVar2 != null) {
            this.M = eVar2;
        } else if (findViewById4 != null) {
            androidx.media3.ui.b bVar3 = new androidx.media3.ui.b(context, attributeSet);
            bVar3.setId(R.id.exo_progress);
            bVar3.setLayoutParams(findViewById4.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById4.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById4);
            viewGroup.removeView(findViewById4);
            viewGroup.addView(bVar3, indexOfChild);
            this.M = bVar3;
        } else {
            this.M = null;
        }
        androidx.media3.ui.e eVar3 = this.M;
        if (eVar3 != null) {
            eVar3.b(bVar2);
        }
        View findViewById5 = findViewById(R.id.exo_play_pause);
        this.f5355w = findViewById5;
        if (findViewById5 != null) {
            findViewById5.setOnClickListener(bVar2);
        }
        View findViewById6 = findViewById(R.id.exo_prev);
        this.u = findViewById6;
        if (findViewById6 != null) {
            findViewById6.setOnClickListener(bVar2);
        }
        View findViewById7 = findViewById(R.id.exo_next);
        this.f5353v = findViewById7;
        if (findViewById7 != null) {
            findViewById7.setOnClickListener(bVar2);
        }
        ThreadLocal<TypedValue> threadLocal = l0.f.f22010a;
        if (context.isRestricted()) {
            bVar = bVar2;
            z18 = z15;
            z19 = z16;
            z20 = z10;
            z21 = z17;
            a10 = null;
        } else {
            bVar = bVar2;
            z18 = z15;
            z19 = z16;
            z20 = z10;
            z21 = z17;
            a10 = l0.f.a(context, R.font.roboto_medium_numbers, new TypedValue(), 0, null, false, false);
        }
        View findViewById8 = findViewById(R.id.exo_rew);
        if (findViewById8 == null) {
            textView = (TextView) findViewById(R.id.exo_rew_with_amount);
        } else {
            textView = null;
        }
        this.A = textView;
        if (textView != null) {
            textView.setTypeface(a10);
        }
        findViewById8 = findViewById8 == null ? textView : findViewById8;
        this.f5359y = findViewById8;
        b bVar4 = bVar;
        if (findViewById8 != null) {
            findViewById8.setOnClickListener(bVar4);
        }
        View findViewById9 = findViewById(R.id.exo_ffwd);
        if (findViewById9 == null) {
            textView2 = (TextView) findViewById(R.id.exo_ffwd_with_amount);
        } else {
            textView2 = null;
        }
        this.f5361z = textView2;
        if (textView2 != null) {
            textView2.setTypeface(a10);
        }
        findViewById9 = findViewById9 == null ? textView2 : findViewById9;
        this.f5357x = findViewById9;
        if (findViewById9 != null) {
            findViewById9.setOnClickListener(bVar4);
        }
        ImageView imageView5 = (ImageView) findViewById(R.id.exo_repeat_toggle);
        this.B = imageView5;
        if (imageView5 != null) {
            imageView5.setOnClickListener(bVar4);
        }
        ImageView imageView6 = (ImageView) findViewById(R.id.exo_shuffle);
        this.C = imageView6;
        if (imageView6 != null) {
            imageView6.setOnClickListener(bVar4);
        }
        Resources resources = context.getResources();
        this.f5324b = resources;
        this.f5329d0 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.e0 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
        View findViewById10 = findViewById(R.id.exo_vr);
        this.D = findViewById10;
        if (findViewById10 != null) {
            l(findViewById10, false);
        }
        q qVar = new q(this);
        this.f5322a = qVar;
        qVar.C = z20;
        g gVar = new g(new String[]{resources.getString(R.string.exo_controls_playback_speed), resources.getString(R.string.exo_track_selection_title_audio)}, new Drawable[]{y.q(context, resources, R.drawable.exo_styled_controls_speed), y.q(context, resources, R.drawable.exo_styled_controls_audiotrack)});
        this.f5331f = gVar;
        this.f5350t = resources.getDimensionPixelSize(R.dimen.exo_settings_offset);
        RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context).inflate(R.layout.exo_styled_settings_list, (ViewGroup) null);
        this.f5330e = recyclerView;
        recyclerView.setAdapter(gVar);
        getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        PopupWindow popupWindow = new PopupWindow((View) recyclerView, -2, -2, true);
        this.f5348s = popupWindow;
        if (y.f11361a < 23) {
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        }
        popupWindow.setOnDismissListener(bVar4);
        this.E0 = true;
        this.f5346r = new f4.c(getResources());
        this.f5333h0 = y.q(context, resources, R.drawable.exo_styled_controls_subtitle_on);
        this.f5335i0 = y.q(context, resources, R.drawable.exo_styled_controls_subtitle_off);
        this.f5336j0 = resources.getString(R.string.exo_controls_cc_enabled_description);
        this.f5337k0 = resources.getString(R.string.exo_controls_cc_disabled_description);
        this.f5342p = new i();
        this.f5344q = new a();
        this.f5334i = new d(resources.getStringArray(R.array.exo_controls_playback_speeds), F0);
        this.f5338l0 = y.q(context, resources, R.drawable.exo_styled_controls_fullscreen_exit);
        this.f5339m0 = y.q(context, resources, R.drawable.exo_styled_controls_fullscreen_enter);
        this.S = y.q(context, resources, R.drawable.exo_styled_controls_repeat_off);
        this.T = y.q(context, resources, R.drawable.exo_styled_controls_repeat_one);
        this.U = y.q(context, resources, R.drawable.exo_styled_controls_repeat_all);
        this.f5325b0 = y.q(context, resources, R.drawable.exo_styled_controls_shuffle_on);
        this.f5327c0 = y.q(context, resources, R.drawable.exo_styled_controls_shuffle_off);
        this.f5340n0 = resources.getString(R.string.exo_controls_fullscreen_exit_description);
        this.f5341o0 = resources.getString(R.string.exo_controls_fullscreen_enter_description);
        this.V = resources.getString(R.string.exo_controls_repeat_off_description);
        this.W = resources.getString(R.string.exo_controls_repeat_one_description);
        this.f5323a0 = resources.getString(R.string.exo_controls_repeat_all_description);
        this.f5332f0 = resources.getString(R.string.exo_controls_shuffle_on_description);
        this.g0 = resources.getString(R.string.exo_controls_shuffle_off_description);
        qVar.h((ViewGroup) findViewById(R.id.exo_bottom_bar), true);
        qVar.h(findViewById9, z12);
        qVar.h(findViewById8, z11);
        qVar.h(findViewById6, z13);
        qVar.h(findViewById7, z14);
        qVar.h(imageView6, z19);
        qVar.h(imageView2, z18);
        qVar.h(findViewById10, z21);
        if (this.f5360y0 != 0) {
            imageView = imageView5;
            z22 = true;
        } else {
            imageView = imageView5;
            z22 = false;
        }
        qVar.h(imageView, z22);
        addOnLayoutChangeListener(new f4.f(this, 0));
    }

    public static void a(c cVar) {
        if (cVar.f5345q0 != null) {
            boolean z10 = !cVar.f5347r0;
            cVar.f5347r0 = z10;
            String str = cVar.f5340n0;
            Drawable drawable = cVar.f5338l0;
            String str2 = cVar.f5341o0;
            Drawable drawable2 = cVar.f5339m0;
            ImageView imageView = cVar.F;
            if (imageView != null) {
                if (z10) {
                    imageView.setImageDrawable(drawable);
                    imageView.setContentDescription(str);
                } else {
                    imageView.setImageDrawable(drawable2);
                    imageView.setContentDescription(str2);
                }
            }
            boolean z11 = cVar.f5347r0;
            ImageView imageView2 = cVar.G;
            if (imageView2 != null) {
                if (z11) {
                    imageView2.setImageDrawable(drawable);
                    imageView2.setContentDescription(str);
                } else {
                    imageView2.setImageDrawable(drawable2);
                    imageView2.setContentDescription(str2);
                }
            }
            InterfaceC0053c interfaceC0053c = cVar.f5345q0;
            if (interfaceC0053c != null) {
                PlayerView.this.getClass();
            }
        }
    }

    public static boolean c(p pVar, t.c cVar) {
        t P;
        int o10;
        if (!pVar.H(17) || (o10 = (P = pVar.P()).o()) <= 1 || o10 > 100) {
            return false;
        }
        for (int i10 = 0; i10 < o10; i10++) {
            if (P.m(i10, cVar).f4233v == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    public static void e(p pVar) {
        int z10 = pVar.z();
        if (z10 == 1 && pVar.H(2)) {
            pVar.e();
        } else if (z10 == 4 && pVar.H(4)) {
            pVar.p();
        }
        if (pVar.H(1)) {
            pVar.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackSpeed(float f10) {
        p pVar = this.f5343p0;
        if (pVar != null && pVar.H(13)) {
            p pVar2 = this.f5343p0;
            pVar2.a(new o(f10, pVar2.d().f4181b));
        }
    }

    public final boolean d(KeyEvent keyEvent) {
        boolean z10;
        int keyCode = keyEvent.getKeyCode();
        p pVar = this.f5343p0;
        if (pVar != null) {
            if (keyCode != 90 && keyCode != 89 && keyCode != 85 && keyCode != 79 && keyCode != 126 && keyCode != 127 && keyCode != 87 && keyCode != 88) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                if (keyEvent.getAction() == 0) {
                    if (keyCode == 90) {
                        if (pVar.z() != 4 && pVar.H(12)) {
                            pVar.V();
                        }
                    } else if (keyCode == 89 && pVar.H(11)) {
                        pVar.X();
                    } else if (keyEvent.getRepeatCount() == 0) {
                        if (keyCode != 79 && keyCode != 85) {
                            if (keyCode != 87) {
                                if (keyCode != 88) {
                                    if (keyCode != 126) {
                                        if (keyCode == 127 && pVar.H(1)) {
                                            pVar.b();
                                        }
                                    } else {
                                        e(pVar);
                                    }
                                } else if (pVar.H(7)) {
                                    pVar.u();
                                }
                            } else if (pVar.H(9)) {
                                pVar.U();
                            }
                        } else {
                            int z11 = pVar.z();
                            if (z11 != 1 && z11 != 4 && pVar.j()) {
                                if (pVar.H(1)) {
                                    pVar.b();
                                }
                            } else {
                                e(pVar);
                            }
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!d(keyEvent) && !super.dispatchKeyEvent(keyEvent)) {
            return false;
        }
        return true;
    }

    public final void f(RecyclerView.f<?> fVar, View view) {
        this.f5330e.setAdapter(fVar);
        r();
        this.E0 = false;
        PopupWindow popupWindow = this.f5348s;
        popupWindow.dismiss();
        this.E0 = true;
        int width = getWidth() - popupWindow.getWidth();
        int i10 = this.f5350t;
        popupWindow.showAsDropDown(view, width - i10, (-popupWindow.getHeight()) - i10);
    }

    public final n0 g(x xVar, int i10) {
        boolean z10;
        t.a aVar = new t.a();
        xd.t<x.a> tVar = xVar.f4311a;
        for (int i11 = 0; i11 < tVar.size(); i11++) {
            x.a aVar2 = tVar.get(i11);
            if (aVar2.f4317b.f4242c == i10) {
                for (int i12 = 0; i12 < aVar2.f4316a; i12++) {
                    if (aVar2.f4319d[i12] != 4) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (z10) {
                        androidx.media3.common.i iVar = aVar2.f4317b.f4243d[i12];
                        if ((iVar.f3965d & 2) == 0) {
                            aVar.b(new j(xVar, i11, i12, this.f5346r.a(iVar)));
                        }
                    }
                }
            }
        }
        return aVar.e();
    }

    public p getPlayer() {
        return this.f5343p0;
    }

    public int getRepeatToggleModes() {
        return this.f5360y0;
    }

    public boolean getShowShuffleButton() {
        return this.f5322a.c(this.C);
    }

    public boolean getShowSubtitleButton() {
        return this.f5322a.c(this.E);
    }

    public int getShowTimeoutMs() {
        return this.f5356w0;
    }

    public boolean getShowVrButton() {
        return this.f5322a.c(this.D);
    }

    public final void h() {
        q qVar = this.f5322a;
        int i10 = qVar.f13552z;
        if (i10 != 3 && i10 != 2) {
            qVar.f();
            if (!qVar.C) {
                qVar.i(2);
            } else if (qVar.f13552z == 1) {
                qVar.f13540m.start();
            } else {
                qVar.f13541n.start();
            }
        }
    }

    public final boolean i() {
        q qVar = this.f5322a;
        if (qVar.f13552z == 0 && qVar.f13529a.j()) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void k() {
        n();
        m();
        q();
        s();
        u();
        o();
        t();
    }

    public final void l(View view, boolean z10) {
        float f10;
        if (view == null) {
            return;
        }
        view.setEnabled(z10);
        if (z10) {
            f10 = this.f5329d0;
        } else {
            f10 = this.e0;
        }
        view.setAlpha(f10);
    }

    public final void m() {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        long j10;
        long j11;
        if (j() && this.f5349s0) {
            p pVar = this.f5343p0;
            if (pVar != null) {
                if (this.f5351t0 && c(pVar, this.Q)) {
                    z11 = pVar.H(10);
                } else {
                    z11 = pVar.H(5);
                }
                z12 = pVar.H(7);
                z13 = pVar.H(11);
                z14 = pVar.H(12);
                z10 = pVar.H(9);
            } else {
                z10 = false;
                z11 = false;
                z12 = false;
                z13 = false;
                z14 = false;
            }
            Resources resources = this.f5324b;
            View view = this.f5359y;
            if (z13) {
                p pVar2 = this.f5343p0;
                if (pVar2 != null) {
                    j11 = pVar2.a0();
                } else {
                    j11 = 5000;
                }
                int i10 = (int) (j11 / 1000);
                TextView textView = this.A;
                if (textView != null) {
                    textView.setText(String.valueOf(i10));
                }
                if (view != null) {
                    view.setContentDescription(resources.getQuantityString(R.plurals.exo_controls_rewind_by_amount_description, i10, Integer.valueOf(i10)));
                }
            }
            View view2 = this.f5357x;
            if (z14) {
                p pVar3 = this.f5343p0;
                if (pVar3 != null) {
                    j10 = pVar3.w();
                } else {
                    j10 = 15000;
                }
                int i11 = (int) (j10 / 1000);
                TextView textView2 = this.f5361z;
                if (textView2 != null) {
                    textView2.setText(String.valueOf(i11));
                }
                if (view2 != null) {
                    view2.setContentDescription(resources.getQuantityString(R.plurals.exo_controls_fastforward_by_amount_description, i11, Integer.valueOf(i11)));
                }
            }
            l(this.u, z12);
            l(view, z13);
            l(view2, z14);
            l(this.f5353v, z10);
            androidx.media3.ui.e eVar = this.M;
            if (eVar != null) {
                eVar.setEnabled(z11);
            }
        }
    }

    public final void n() {
        View view;
        boolean z10;
        int i10;
        int i11;
        if (j() && this.f5349s0 && (view = this.f5355w) != null) {
            p pVar = this.f5343p0;
            boolean z11 = true;
            if (pVar != null && pVar.z() != 4 && this.f5343p0.z() != 1 && this.f5343p0.j()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                i10 = R.drawable.exo_styled_controls_pause;
            } else {
                i10 = R.drawable.exo_styled_controls_play;
            }
            if (z10) {
                i11 = R.string.exo_controls_pause_description;
            } else {
                i11 = R.string.exo_controls_play_description;
            }
            Context context = getContext();
            Resources resources = this.f5324b;
            ((ImageView) view).setImageDrawable(y.q(context, resources, i10));
            view.setContentDescription(resources.getString(i11));
            p pVar2 = this.f5343p0;
            if (pVar2 == null || !pVar2.H(1) || (this.f5343p0.H(17) && this.f5343p0.P().p())) {
                z11 = false;
            }
            l(view, z11);
        }
    }

    public final void o() {
        d dVar;
        p pVar = this.f5343p0;
        if (pVar == null) {
            return;
        }
        float f10 = pVar.d().f4180a;
        boolean z10 = false;
        float f11 = Float.MAX_VALUE;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            dVar = this.f5334i;
            float[] fArr = dVar.f5366e;
            if (i10 >= fArr.length) {
                break;
            }
            float abs = Math.abs(f10 - fArr[i10]);
            if (abs < f11) {
                i11 = i10;
                f11 = abs;
            }
            i10++;
        }
        dVar.f5367f = i11;
        String str = dVar.f5365d[i11];
        g gVar = this.f5331f;
        gVar.f5374e[0] = str;
        if (gVar.C(1) || gVar.C(0)) {
            z10 = true;
        }
        l(this.H, z10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q qVar = this.f5322a;
        qVar.f13529a.addOnLayoutChangeListener(qVar.f13550x);
        this.f5349s0 = true;
        if (i()) {
            qVar.g();
        }
        k();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q qVar = this.f5322a;
        qVar.f13529a.removeOnLayoutChangeListener(qVar.f13550x);
        this.f5349s0 = false;
        removeCallbacks(this.R);
        qVar.f();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        View view = this.f5322a.f13530b;
        if (view != null) {
            view.layout(0, 0, i12 - i10, i13 - i11);
        }
    }

    public final void p() {
        long j10;
        long j11;
        int z10;
        long j12;
        if (j() && this.f5349s0) {
            p pVar = this.f5343p0;
            if (pVar != null && pVar.H(16)) {
                j10 = pVar.x() + this.D0;
                j11 = pVar.T() + this.D0;
            } else {
                j10 = 0;
                j11 = 0;
            }
            TextView textView = this.L;
            if (textView != null && !this.f5354v0) {
                textView.setText(y.z(this.N, this.O, j10));
            }
            androidx.media3.ui.e eVar = this.M;
            if (eVar != null) {
                eVar.setPosition(j10);
                eVar.setBufferedPosition(j11);
            }
            n1.g gVar = this.R;
            removeCallbacks(gVar);
            if (pVar == null) {
                z10 = 1;
            } else {
                z10 = pVar.z();
            }
            long j13 = 1000;
            if (pVar != null && pVar.C()) {
                if (eVar != null) {
                    j12 = eVar.getPreferredUpdateDelay();
                } else {
                    j12 = 1000;
                }
                long min = Math.min(j12, 1000 - (j10 % 1000));
                float f10 = pVar.d().f4180a;
                if (f10 > 0.0f) {
                    j13 = ((float) min) / f10;
                }
                postDelayed(gVar, y.i(j13, this.f5358x0, 1000L));
                return;
            }
            if (z10 != 4 && z10 != 1) {
                postDelayed(gVar, 1000L);
            }
        }
    }

    public final void q() {
        ImageView imageView;
        if (j() && this.f5349s0 && (imageView = this.B) != null) {
            if (this.f5360y0 == 0) {
                l(imageView, false);
                return;
            }
            p pVar = this.f5343p0;
            String str = this.V;
            Drawable drawable = this.S;
            if (pVar != null && pVar.H(15)) {
                l(imageView, true);
                int O = pVar.O();
                if (O != 0) {
                    if (O != 1) {
                        if (O == 2) {
                            imageView.setImageDrawable(this.U);
                            imageView.setContentDescription(this.f5323a0);
                            return;
                        }
                        return;
                    }
                    imageView.setImageDrawable(this.T);
                    imageView.setContentDescription(this.W);
                    return;
                }
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
                return;
            }
            l(imageView, false);
            imageView.setImageDrawable(drawable);
            imageView.setContentDescription(str);
        }
    }

    public final void r() {
        RecyclerView recyclerView = this.f5330e;
        recyclerView.measure(0, 0);
        int width = getWidth();
        int i10 = this.f5350t;
        int min = Math.min(recyclerView.getMeasuredWidth(), width - (i10 * 2));
        PopupWindow popupWindow = this.f5348s;
        popupWindow.setWidth(min);
        popupWindow.setHeight(Math.min(getHeight() - (i10 * 2), recyclerView.getMeasuredHeight()));
    }

    public final void s() {
        ImageView imageView;
        if (j() && this.f5349s0 && (imageView = this.C) != null) {
            p pVar = this.f5343p0;
            if (!this.f5322a.c(imageView)) {
                l(imageView, false);
                return;
            }
            String str = this.g0;
            Drawable drawable = this.f5327c0;
            if (pVar != null && pVar.H(14)) {
                l(imageView, true);
                if (pVar.R()) {
                    drawable = this.f5325b0;
                }
                imageView.setImageDrawable(drawable);
                if (pVar.R()) {
                    str = this.f5332f0;
                }
                imageView.setContentDescription(str);
                return;
            }
            l(imageView, false);
            imageView.setImageDrawable(drawable);
            imageView.setContentDescription(str);
        }
    }

    public void setAnimationEnabled(boolean z10) {
        this.f5322a.C = z10;
    }

    @Deprecated
    public void setOnFullScreenModeChangedListener(InterfaceC0053c interfaceC0053c) {
        boolean z10;
        this.f5345q0 = interfaceC0053c;
        boolean z11 = true;
        if (interfaceC0053c != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        ImageView imageView = this.F;
        if (imageView != null) {
            if (z10) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
        if (interfaceC0053c == null) {
            z11 = false;
        }
        ImageView imageView2 = this.G;
        if (imageView2 != null) {
            if (z11) {
                imageView2.setVisibility(0);
            } else {
                imageView2.setVisibility(8);
            }
        }
    }

    public void setPlayer(p pVar) {
        boolean z10;
        boolean z11 = true;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.i(z10);
        if (pVar != null && pVar.Q() != Looper.getMainLooper()) {
            z11 = false;
        }
        ac.g.c(z11);
        p pVar2 = this.f5343p0;
        if (pVar2 == pVar) {
            return;
        }
        b bVar = this.f5326c;
        if (pVar2 != null) {
            pVar2.E(bVar);
        }
        this.f5343p0 = pVar;
        if (pVar != null) {
            pVar.M(bVar);
        }
        k();
    }

    public void setRepeatToggleModes(int i10) {
        this.f5360y0 = i10;
        p pVar = this.f5343p0;
        boolean z10 = false;
        if (pVar != null && pVar.H(15)) {
            int O = this.f5343p0.O();
            if (i10 == 0 && O != 0) {
                this.f5343p0.I(0);
            } else if (i10 == 1 && O == 2) {
                this.f5343p0.I(1);
            } else if (i10 == 2 && O == 1) {
                this.f5343p0.I(2);
            }
        }
        if (i10 != 0) {
            z10 = true;
        }
        this.f5322a.h(this.B, z10);
        q();
    }

    public void setShowFastForwardButton(boolean z10) {
        this.f5322a.h(this.f5357x, z10);
        m();
    }

    public void setShowMultiWindowTimeBar(boolean z10) {
        this.f5351t0 = z10;
        t();
    }

    public void setShowNextButton(boolean z10) {
        this.f5322a.h(this.f5353v, z10);
        m();
    }

    public void setShowPreviousButton(boolean z10) {
        this.f5322a.h(this.u, z10);
        m();
    }

    public void setShowRewindButton(boolean z10) {
        this.f5322a.h(this.f5359y, z10);
        m();
    }

    public void setShowShuffleButton(boolean z10) {
        this.f5322a.h(this.C, z10);
        s();
    }

    public void setShowSubtitleButton(boolean z10) {
        this.f5322a.h(this.E, z10);
    }

    public void setShowTimeoutMs(int i10) {
        this.f5356w0 = i10;
        if (i()) {
            this.f5322a.g();
        }
    }

    public void setShowVrButton(boolean z10) {
        this.f5322a.h(this.D, z10);
    }

    public void setTimeBarMinUpdateInterval(int i10) {
        this.f5358x0 = y.h(i10, 16, CloseCodes.NORMAL_CLOSURE);
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        boolean z10;
        View view = this.D;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            if (onClickListener != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            l(view, z10);
        }
    }

    public final void t() {
        boolean z10;
        androidx.media3.common.t tVar;
        long j10;
        long j11;
        int i10;
        int i11;
        int i12;
        androidx.media3.common.t tVar2;
        androidx.media3.common.t tVar3;
        boolean z11;
        boolean z12;
        int length;
        p pVar = this.f5343p0;
        if (pVar == null) {
            return;
        }
        boolean z13 = this.f5351t0;
        boolean z14 = false;
        boolean z15 = true;
        t.c cVar = this.Q;
        if (z13 && c(pVar, cVar)) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f5352u0 = z10;
        this.D0 = 0L;
        if (pVar.H(17)) {
            tVar = pVar.P();
        } else {
            tVar = androidx.media3.common.t.f4207a;
        }
        long j12 = -9223372036854775807L;
        if (!tVar.p()) {
            int G = pVar.G();
            boolean z16 = this.f5352u0;
            if (z16) {
                i11 = 0;
            } else {
                i11 = G;
            }
            if (z16) {
                i12 = tVar.o() - 1;
            } else {
                i12 = G;
            }
            i10 = 0;
            j11 = 0;
            while (true) {
                if (i11 > i12) {
                    break;
                }
                if (i11 == G) {
                    this.D0 = y.U(j11);
                }
                tVar.m(i11, cVar);
                if (cVar.f4233v == j12) {
                    ac.g.i(this.f5352u0 ^ z15);
                    break;
                }
                int i13 = cVar.f4234w;
                while (i13 <= cVar.f4235x) {
                    t.b bVar = this.P;
                    tVar.f(i13, bVar, z14);
                    androidx.media3.common.a aVar = bVar.f4219i;
                    int i14 = aVar.f3882e;
                    while (i14 < aVar.f3879b) {
                        long d5 = bVar.d(i14);
                        int i15 = G;
                        if (d5 == Long.MIN_VALUE) {
                            tVar2 = tVar;
                            long j13 = bVar.f4216d;
                            if (j13 == j12) {
                                tVar3 = tVar2;
                                i14++;
                                G = i15;
                                tVar = tVar3;
                                j12 = -9223372036854775807L;
                            } else {
                                d5 = j13;
                            }
                        } else {
                            tVar2 = tVar;
                        }
                        long j14 = d5 + bVar.f4217e;
                        if (j14 >= 0) {
                            long[] jArr = this.f5362z0;
                            if (i10 == jArr.length) {
                                if (jArr.length == 0) {
                                    length = 1;
                                } else {
                                    length = jArr.length * 2;
                                }
                                this.f5362z0 = Arrays.copyOf(jArr, length);
                                this.A0 = Arrays.copyOf(this.A0, length);
                            }
                            this.f5362z0[i10] = y.U(j11 + j14);
                            boolean[] zArr = this.A0;
                            a.C0036a a10 = bVar.f4219i.a(i14);
                            int i16 = a10.f3893b;
                            if (i16 == -1) {
                                tVar3 = tVar2;
                            } else {
                                int i17 = 0;
                                while (true) {
                                    tVar3 = tVar2;
                                    if (i17 < i16) {
                                        int i18 = a10.f3896e[i17];
                                        if (i18 == 0) {
                                            break;
                                        }
                                        a.C0036a c0036a = a10;
                                        z11 = true;
                                        if (i18 == 1) {
                                            break;
                                        }
                                        i17++;
                                        tVar2 = tVar3;
                                        a10 = c0036a;
                                    } else {
                                        z11 = true;
                                        z12 = false;
                                        break;
                                    }
                                }
                                zArr[i10] = z12 ^ z11;
                                i10++;
                            }
                            z11 = true;
                            z12 = z11;
                            zArr[i10] = z12 ^ z11;
                            i10++;
                        } else {
                            tVar3 = tVar2;
                        }
                        i14++;
                        G = i15;
                        tVar = tVar3;
                        j12 = -9223372036854775807L;
                    }
                    i13++;
                    z15 = true;
                    tVar = tVar;
                    z14 = false;
                    j12 = -9223372036854775807L;
                }
                j11 += cVar.f4233v;
                i11++;
                z15 = z15;
                tVar = tVar;
                z14 = false;
                j12 = -9223372036854775807L;
            }
        } else {
            if (pVar.H(16)) {
                long l10 = pVar.l();
                if (l10 != -9223372036854775807L) {
                    j10 = y.K(l10);
                    j11 = j10;
                    i10 = 0;
                }
            }
            j10 = 0;
            j11 = j10;
            i10 = 0;
        }
        long U = y.U(j11);
        TextView textView = this.K;
        if (textView != null) {
            textView.setText(y.z(this.N, this.O, U));
        }
        androidx.media3.ui.e eVar = this.M;
        if (eVar != null) {
            eVar.setDuration(U);
            long[] jArr2 = this.B0;
            int length2 = jArr2.length;
            int i19 = i10 + length2;
            long[] jArr3 = this.f5362z0;
            if (i19 > jArr3.length) {
                this.f5362z0 = Arrays.copyOf(jArr3, i19);
                this.A0 = Arrays.copyOf(this.A0, i19);
            }
            System.arraycopy(jArr2, 0, this.f5362z0, i10, length2);
            System.arraycopy(this.C0, 0, this.A0, i10, length2);
            eVar.a(this.f5362z0, this.A0, i19);
        }
        p();
    }

    public final void u() {
        boolean z10;
        i iVar = this.f5342p;
        iVar.getClass();
        iVar.f5382d = Collections.emptyList();
        a aVar = this.f5344q;
        aVar.getClass();
        aVar.f5382d = Collections.emptyList();
        p pVar = this.f5343p0;
        boolean z11 = false;
        ImageView imageView = this.E;
        if (pVar != null && pVar.H(30) && this.f5343p0.H(29)) {
            x A = this.f5343p0.A();
            n0 g4 = g(A, 1);
            aVar.f5382d = g4;
            c cVar = c.this;
            p pVar2 = cVar.f5343p0;
            pVar2.getClass();
            w S = pVar2.S();
            boolean isEmpty = g4.isEmpty();
            g gVar = cVar.f5331f;
            if (isEmpty) {
                gVar.f5374e[1] = cVar.getResources().getString(R.string.exo_track_selection_none);
            } else if (!aVar.F(S)) {
                gVar.f5374e[1] = cVar.getResources().getString(R.string.exo_track_selection_auto);
            } else {
                int i10 = 0;
                while (true) {
                    if (i10 >= g4.f35470d) {
                        break;
                    }
                    j jVar = (j) g4.get(i10);
                    if (jVar.f5379a.f4320e[jVar.f5380b]) {
                        gVar.f5374e[1] = jVar.f5381c;
                        break;
                    }
                    i10++;
                }
            }
            if (this.f5322a.c(imageView)) {
                iVar.F(g(A, 3));
            } else {
                iVar.F(n0.f35468e);
            }
        }
        if (iVar.m() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        l(imageView, z10);
        g gVar2 = this.f5331f;
        if (gVar2.C(1) || gVar2.C(0)) {
            z11 = true;
        }
        l(this.H, z11);
    }

    /* compiled from: PlayerControlView.java */
    /* loaded from: classes.dex */
    public final class i extends k {
        public i() {
            super();
        }

        @Override // androidx.media3.ui.c.k, androidx.recyclerview.widget.RecyclerView.f
        /* renamed from: C, reason: merged with bridge method [inline-methods] */
        public final void s(h hVar, int i10) {
            int i11;
            super.s(hVar, i10);
            if (i10 > 0) {
                j jVar = this.f5382d.get(i10 - 1);
                if (jVar.f5379a.f4320e[jVar.f5380b]) {
                    i11 = 0;
                } else {
                    i11 = 4;
                }
                hVar.f5377v.setVisibility(i11);
            }
        }

        @Override // androidx.media3.ui.c.k
        public final void D(h hVar) {
            int i10;
            boolean z10;
            hVar.u.setText(R.string.exo_track_selection_none);
            int i11 = 0;
            int i12 = 0;
            while (true) {
                i10 = 1;
                if (i12 < this.f5382d.size()) {
                    j jVar = this.f5382d.get(i12);
                    if (jVar.f5379a.f4320e[jVar.f5380b]) {
                        z10 = false;
                        break;
                    }
                    i12++;
                } else {
                    z10 = true;
                    break;
                }
            }
            if (!z10) {
                i11 = 4;
            }
            hVar.f5377v.setVisibility(i11);
            hVar.f5531a.setOnClickListener(new f4.e(this, i10));
        }

        public final void F(List<j> list) {
            Drawable drawable;
            String str;
            boolean z10 = false;
            int i10 = 0;
            while (true) {
                if (i10 >= ((n0) list).f35470d) {
                    break;
                }
                j jVar = (j) ((n0) list).get(i10);
                if (jVar.f5379a.f4320e[jVar.f5380b]) {
                    z10 = true;
                    break;
                }
                i10++;
            }
            c cVar = c.this;
            ImageView imageView = cVar.E;
            if (imageView != null) {
                if (z10) {
                    drawable = cVar.f5333h0;
                } else {
                    drawable = cVar.f5335i0;
                }
                imageView.setImageDrawable(drawable);
                if (z10) {
                    str = cVar.f5336j0;
                } else {
                    str = cVar.f5337k0;
                }
                cVar.E.setContentDescription(str);
            }
            this.f5382d = list;
        }

        @Override // androidx.media3.ui.c.k
        public final void E(String str) {
        }
    }

    public void setProgressUpdateListener(e eVar) {
    }
}
