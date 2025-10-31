package androidx.media3.ui;

import a2.i;
import a3.j;
import ac.g;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.p;
import androidx.media3.common.t;
import androidx.media3.common.x;
import androidx.media3.common.y;
import androidx.media3.ui.AspectRatioFrameLayout;
import androidx.media3.ui.c;
import com.uniqlo.sg.catalogue.R;
import f4.q;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class PlayerView extends FrameLayout {
    public static final /* synthetic */ int H = 0;
    public boolean A;
    public CharSequence B;
    public int C;
    public boolean D;
    public boolean E;
    public boolean F;
    public int G;

    /* renamed from: a, reason: collision with root package name */
    public final a f5253a;

    /* renamed from: b, reason: collision with root package name */
    public final AspectRatioFrameLayout f5254b;

    /* renamed from: c, reason: collision with root package name */
    public final View f5255c;

    /* renamed from: d, reason: collision with root package name */
    public final View f5256d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f5257e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f5258f;

    /* renamed from: i, reason: collision with root package name */
    public final SubtitleView f5259i;

    /* renamed from: p, reason: collision with root package name */
    public final View f5260p;

    /* renamed from: q, reason: collision with root package name */
    public final TextView f5261q;

    /* renamed from: r, reason: collision with root package name */
    public final androidx.media3.ui.c f5262r;

    /* renamed from: s, reason: collision with root package name */
    public final FrameLayout f5263s;

    /* renamed from: t, reason: collision with root package name */
    public final FrameLayout f5264t;
    public p u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f5265v;

    /* renamed from: w, reason: collision with root package name */
    public c.l f5266w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f5267x;

    /* renamed from: y, reason: collision with root package name */
    public Drawable f5268y;

    /* renamed from: z, reason: collision with root package name */
    public int f5269z;

    /* loaded from: classes.dex */
    public final class a implements p.c, View.OnLayoutChangeListener, View.OnClickListener, c.l, c.InterfaceC0053c {

        /* renamed from: a, reason: collision with root package name */
        public final t.b f5270a = new t.b();

        /* renamed from: b, reason: collision with root package name */
        public Object f5271b;

        public a() {
        }

        @Override // androidx.media3.common.p.c
        public final void D(int i10, boolean z10) {
            int i11 = PlayerView.H;
            PlayerView playerView = PlayerView.this;
            playerView.i();
            if (playerView.b() && playerView.E) {
                androidx.media3.ui.c cVar = playerView.f5262r;
                if (cVar != null) {
                    cVar.h();
                    return;
                }
                return;
            }
            playerView.c(false);
        }

        @Override // androidx.media3.common.p.c
        public final void F(int i10) {
            int i11 = PlayerView.H;
            PlayerView playerView = PlayerView.this;
            playerView.i();
            playerView.k();
            if (playerView.b() && playerView.E) {
                androidx.media3.ui.c cVar = playerView.f5262r;
                if (cVar != null) {
                    cVar.h();
                    return;
                }
                return;
            }
            playerView.c(false);
        }

        @Override // androidx.media3.ui.c.l
        public final void G(int i10) {
            int i11 = PlayerView.H;
            PlayerView playerView = PlayerView.this;
            playerView.j();
            playerView.getClass();
        }

        @Override // androidx.media3.common.p.c
        public final void W() {
            View view = PlayerView.this.f5255c;
            if (view != null) {
                view.setVisibility(4);
            }
        }

        @Override // androidx.media3.common.p.c
        public final void Y(x xVar) {
            t tVar;
            PlayerView playerView = PlayerView.this;
            p pVar = playerView.u;
            pVar.getClass();
            if (pVar.H(17)) {
                tVar = pVar.P();
            } else {
                tVar = t.f4207a;
            }
            if (tVar.p()) {
                this.f5271b = null;
            } else {
                boolean H = pVar.H(30);
                t.b bVar = this.f5270a;
                if (H && !pVar.A().f4311a.isEmpty()) {
                    this.f5271b = tVar.f(pVar.m(), bVar, true).f4214b;
                } else {
                    Object obj = this.f5271b;
                    if (obj != null) {
                        int b9 = tVar.b(obj);
                        if (b9 != -1) {
                            if (pVar.G() == tVar.f(b9, bVar, false).f4215c) {
                                return;
                            }
                        }
                        this.f5271b = null;
                    }
                }
            }
            playerView.l(false);
        }

        @Override // androidx.media3.common.p.c
        public final void b(y yVar) {
            int i10 = PlayerView.H;
            PlayerView.this.h();
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int i10 = PlayerView.H;
            PlayerView.this.g();
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            PlayerView.a((TextureView) view, PlayerView.this.G);
        }

        @Override // androidx.media3.common.p.c
        public final void u(c2.b bVar) {
            SubtitleView subtitleView = PlayerView.this.f5259i;
            if (subtitleView != null) {
                subtitleView.setCues(bVar.f7062a);
            }
        }

        @Override // androidx.media3.common.p.c
        public final void y(int i10, p.d dVar, p.d dVar2) {
            androidx.media3.ui.c cVar;
            int i11 = PlayerView.H;
            PlayerView playerView = PlayerView.this;
            if (playerView.b() && playerView.E && (cVar = playerView.f5262r) != null) {
                cVar.h();
            }
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a();
    }

    /* loaded from: classes.dex */
    public interface c {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        int i10;
        boolean z10;
        int i11;
        int i12;
        int i13;
        boolean z11;
        int i14;
        boolean z12;
        boolean z13;
        int i15;
        boolean z14;
        int i16;
        boolean z15;
        int i17;
        boolean z16;
        boolean z17;
        int i18;
        boolean z18;
        a aVar = new a();
        this.f5253a = aVar;
        if (isInEditMode()) {
            this.f5254b = null;
            this.f5255c = null;
            this.f5256d = null;
            this.f5257e = false;
            this.f5258f = null;
            this.f5259i = null;
            this.f5260p = null;
            this.f5261q = null;
            this.f5262r = null;
            this.f5263s = null;
            this.f5264t = null;
            ImageView imageView = new ImageView(context);
            if (d2.y.f11361a >= 23) {
                Resources resources = getResources();
                imageView.setImageDrawable(d2.y.q(context, resources, R.drawable.exo_edit_mode_logo));
                imageView.setBackgroundColor(resources.getColor(R.color.exo_edit_mode_background_color, null));
            } else {
                Resources resources2 = getResources();
                imageView.setImageDrawable(d2.y.q(context, resources2, R.drawable.exo_edit_mode_logo));
                imageView.setBackgroundColor(resources2.getColor(R.color.exo_edit_mode_background_color));
            }
            addView(imageView);
            return;
        }
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, mp.t.f23590z, 0, 0);
            try {
                z12 = obtainStyledAttributes.hasValue(27);
                i14 = obtainStyledAttributes.getColor(27, 0);
                int resourceId = obtainStyledAttributes.getResourceId(14, R.layout.exo_player_view);
                z13 = obtainStyledAttributes.getBoolean(32, true);
                i15 = obtainStyledAttributes.getResourceId(8, 0);
                boolean z19 = obtainStyledAttributes.getBoolean(33, true);
                i11 = obtainStyledAttributes.getInt(28, 1);
                i12 = obtainStyledAttributes.getInt(16, 0);
                int i19 = obtainStyledAttributes.getInt(25, 5000);
                boolean z20 = obtainStyledAttributes.getBoolean(10, true);
                boolean z21 = obtainStyledAttributes.getBoolean(3, true);
                int integer = obtainStyledAttributes.getInteger(22, 0);
                this.A = obtainStyledAttributes.getBoolean(11, this.A);
                boolean z22 = obtainStyledAttributes.getBoolean(9, true);
                obtainStyledAttributes.recycle();
                z11 = z21;
                i13 = integer;
                z14 = z19;
                z15 = z22;
                z10 = z20;
                i10 = i19;
                i16 = resourceId;
            } catch (Throwable th2) {
                obtainStyledAttributes.recycle();
                throw th2;
            }
        } else {
            i10 = 5000;
            z10 = true;
            i11 = 1;
            i12 = 0;
            i13 = 0;
            z11 = true;
            i14 = 0;
            z12 = false;
            z13 = true;
            i15 = 0;
            z14 = true;
            i16 = R.layout.exo_player_view;
            z15 = true;
        }
        LayoutInflater.from(context).inflate(i16, this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(R.id.exo_content_frame);
        this.f5254b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setResizeMode(i12);
        }
        View findViewById = findViewById(R.id.exo_shutter);
        this.f5255c = findViewById;
        if (findViewById != null && z12) {
            findViewById.setBackgroundColor(i14);
        }
        if (aspectRatioFrameLayout != null && i11 != 0) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        this.f5256d = new SurfaceView(context);
                    } else {
                        try {
                            int i20 = z2.d.f37904b;
                            this.f5256d = (View) z2.d.class.getConstructor(Context.class).newInstance(context);
                        } catch (Exception e10) {
                            throw new IllegalStateException("video_decoder_gl_surface_view requires an ExoPlayer dependency", e10);
                        }
                    }
                } else {
                    try {
                        int i21 = j.f219t;
                        this.f5256d = (View) j.class.getConstructor(Context.class).newInstance(context);
                        z16 = true;
                        this.f5256d.setLayoutParams(layoutParams);
                        this.f5256d.setOnClickListener(aVar);
                        i17 = 0;
                        this.f5256d.setClickable(false);
                        aspectRatioFrameLayout.addView(this.f5256d, 0);
                    } catch (Exception e11) {
                        throw new IllegalStateException("spherical_gl_surface_view requires an ExoPlayer dependency", e11);
                    }
                }
            } else {
                this.f5256d = new TextureView(context);
            }
            z16 = false;
            this.f5256d.setLayoutParams(layoutParams);
            this.f5256d.setOnClickListener(aVar);
            i17 = 0;
            this.f5256d.setClickable(false);
            aspectRatioFrameLayout.addView(this.f5256d, 0);
        } else {
            i17 = 0;
            this.f5256d = null;
            z16 = false;
        }
        this.f5257e = z16;
        this.f5263s = (FrameLayout) findViewById(R.id.exo_ad_overlay);
        this.f5264t = (FrameLayout) findViewById(R.id.exo_overlay);
        ImageView imageView2 = (ImageView) findViewById(R.id.exo_artwork);
        this.f5258f = imageView2;
        if (z13 && imageView2 != null) {
            z17 = 1;
        } else {
            z17 = i17;
        }
        this.f5267x = z17;
        if (i15 != 0) {
            this.f5268y = j0.a.getDrawable(getContext(), i15);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(R.id.exo_subtitles);
        this.f5259i = subtitleView;
        if (subtitleView != null) {
            subtitleView.a();
            subtitleView.b();
        }
        View findViewById2 = findViewById(R.id.exo_buffering);
        this.f5260p = findViewById2;
        if (findViewById2 != null) {
            findViewById2.setVisibility(8);
        }
        this.f5269z = i13;
        TextView textView = (TextView) findViewById(R.id.exo_error_message);
        this.f5261q = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        androidx.media3.ui.c cVar = (androidx.media3.ui.c) findViewById(R.id.exo_controller);
        View findViewById3 = findViewById(R.id.exo_controller_placeholder);
        if (cVar != null) {
            this.f5262r = cVar;
        } else if (findViewById3 != null) {
            androidx.media3.ui.c cVar2 = new androidx.media3.ui.c(context, attributeSet);
            this.f5262r = cVar2;
            cVar2.setId(R.id.exo_controller);
            cVar2.setLayoutParams(findViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById3.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById3);
            viewGroup.removeView(findViewById3);
            viewGroup.addView(cVar2, indexOfChild);
        } else {
            this.f5262r = null;
        }
        androidx.media3.ui.c cVar3 = this.f5262r;
        if (cVar3 != null) {
            i18 = i10;
        } else {
            i18 = i17;
        }
        this.C = i18;
        this.F = z10;
        this.D = z11;
        this.E = z15;
        if (z14 && cVar3 != null) {
            z18 = 1;
        } else {
            z18 = i17;
        }
        this.f5265v = z18;
        if (cVar3 != null) {
            q qVar = cVar3.f5322a;
            int i22 = qVar.f13552z;
            if (i22 != 3 && i22 != 2) {
                qVar.f();
                qVar.i(2);
            }
            this.f5262r.f5328d.add(aVar);
        }
        if (z14) {
            setClickable(true);
        }
        j();
    }

    public static void a(TextureView textureView, int i10) {
        Matrix matrix = new Matrix();
        float width = textureView.getWidth();
        float height = textureView.getHeight();
        if (width != 0.0f && height != 0.0f && i10 != 0) {
            float f10 = width / 2.0f;
            float f11 = height / 2.0f;
            matrix.postRotate(i10, f10, f11);
            RectF rectF = new RectF(0.0f, 0.0f, width, height);
            RectF rectF2 = new RectF();
            matrix.mapRect(rectF2, rectF);
            matrix.postScale(width / rectF2.width(), height / rectF2.height(), f10, f11);
        }
        textureView.setTransform(matrix);
    }

    public final boolean b() {
        p pVar = this.u;
        if (pVar != null && pVar.H(16) && this.u.g() && this.u.j()) {
            return true;
        }
        return false;
    }

    public final void c(boolean z10) {
        boolean z11;
        if ((!b() || !this.E) && m()) {
            androidx.media3.ui.c cVar = this.f5262r;
            if (cVar.i() && cVar.getShowTimeoutMs() <= 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean e10 = e();
            if (z10 || z11 || e10) {
                f(e10);
            }
        }
    }

    public final boolean d(Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                float f10 = intrinsicWidth / intrinsicHeight;
                AspectRatioFrameLayout aspectRatioFrameLayout = this.f5254b;
                if (aspectRatioFrameLayout != null) {
                    aspectRatioFrameLayout.setAspectRatio(f10);
                }
                ImageView imageView = this.f5258f;
                imageView.setImageDrawable(drawable);
                imageView.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z10;
        boolean z11;
        p pVar = this.u;
        if (pVar != null && pVar.H(16) && this.u.g()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode != 19 && keyCode != 270 && keyCode != 22 && keyCode != 271 && keyCode != 20 && keyCode != 269 && keyCode != 21 && keyCode != 268 && keyCode != 23) {
            z10 = false;
        } else {
            z10 = true;
        }
        androidx.media3.ui.c cVar = this.f5262r;
        if (z10 && m() && !cVar.i()) {
            c(true);
        } else {
            if (m() && cVar.d(keyEvent)) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11 && !super.dispatchKeyEvent(keyEvent)) {
                if (!z10 || !m()) {
                    return false;
                }
                c(true);
                return false;
            }
            c(true);
        }
        return true;
    }

    public final boolean e() {
        p pVar = this.u;
        if (pVar == null) {
            return true;
        }
        int z10 = pVar.z();
        if (this.D && (!this.u.H(17) || !this.u.P().p())) {
            if (z10 == 1 || z10 == 4) {
                return true;
            }
            p pVar2 = this.u;
            pVar2.getClass();
            if (!pVar2.j()) {
                return true;
            }
        }
        return false;
    }

    public final void f(boolean z10) {
        int i10;
        if (!m()) {
            return;
        }
        if (z10) {
            i10 = 0;
        } else {
            i10 = this.C;
        }
        androidx.media3.ui.c cVar = this.f5262r;
        cVar.setShowTimeoutMs(i10);
        q qVar = cVar.f5322a;
        androidx.media3.ui.c cVar2 = qVar.f13529a;
        if (!cVar2.j()) {
            cVar2.setVisibility(0);
            cVar2.k();
            View view = cVar2.f5355w;
            if (view != null) {
                view.requestFocus();
            }
        }
        qVar.k();
    }

    public final void g() {
        if (m() && this.u != null) {
            androidx.media3.ui.c cVar = this.f5262r;
            if (!cVar.i()) {
                c(true);
            } else if (this.F) {
                cVar.h();
            }
        }
    }

    public List<a2.a> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        if (this.f5264t != null) {
            arrayList.add(new a2.a(0));
        }
        if (this.f5262r != null) {
            arrayList.add(new a2.a());
        }
        return xd.t.q(arrayList);
    }

    public ViewGroup getAdViewGroup() {
        FrameLayout frameLayout = this.f5263s;
        g.k(frameLayout, "exo_ad_overlay must be present for ad playback");
        return frameLayout;
    }

    public boolean getControllerAutoShow() {
        return this.D;
    }

    public boolean getControllerHideOnTouch() {
        return this.F;
    }

    public int getControllerShowTimeoutMs() {
        return this.C;
    }

    public Drawable getDefaultArtwork() {
        return this.f5268y;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.f5264t;
    }

    public p getPlayer() {
        return this.u;
    }

    public int getResizeMode() {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.f5254b;
        g.j(aspectRatioFrameLayout);
        return aspectRatioFrameLayout.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.f5259i;
    }

    public boolean getUseArtwork() {
        return this.f5267x;
    }

    public boolean getUseController() {
        return this.f5265v;
    }

    public View getVideoSurfaceView() {
        return this.f5256d;
    }

    public final void h() {
        y yVar;
        float f10;
        p pVar = this.u;
        if (pVar != null) {
            yVar = pVar.o();
        } else {
            yVar = y.f4321e;
        }
        int i10 = yVar.f4322a;
        float f11 = 0.0f;
        int i11 = yVar.f4323b;
        if (i11 != 0 && i10 != 0) {
            f10 = (i10 * yVar.f4325d) / i11;
        } else {
            f10 = 0.0f;
        }
        View view = this.f5256d;
        if (view instanceof TextureView) {
            int i12 = yVar.f4324c;
            if (f10 > 0.0f && (i12 == 90 || i12 == 270)) {
                f10 = 1.0f / f10;
            }
            int i13 = this.G;
            a aVar = this.f5253a;
            if (i13 != 0) {
                view.removeOnLayoutChangeListener(aVar);
            }
            this.G = i12;
            if (i12 != 0) {
                view.addOnLayoutChangeListener(aVar);
            }
            a((TextureView) view, this.G);
        }
        if (!this.f5257e) {
            f11 = f10;
        }
        AspectRatioFrameLayout aspectRatioFrameLayout = this.f5254b;
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f11);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        if (r5.u.j() == false) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i() {
        boolean z10;
        View view = this.f5260p;
        if (view != null) {
            p pVar = this.u;
            int i10 = 0;
            if (pVar != null && pVar.z() == 2) {
                int i11 = this.f5269z;
                z10 = true;
                if (i11 != 2) {
                    if (i11 == 1) {
                    }
                }
                if (!z10) {
                    i10 = 8;
                }
                view.setVisibility(i10);
            }
            z10 = false;
            if (!z10) {
            }
            view.setVisibility(i10);
        }
    }

    public final void j() {
        String str = null;
        androidx.media3.ui.c cVar = this.f5262r;
        if (cVar != null && this.f5265v) {
            if (cVar.i()) {
                if (this.F) {
                    str = getResources().getString(R.string.exo_controls_hide);
                }
                setContentDescription(str);
                return;
            }
            setContentDescription(getResources().getString(R.string.exo_controls_show));
            return;
        }
        setContentDescription(null);
    }

    public final void k() {
        TextView textView = this.f5261q;
        if (textView != null) {
            CharSequence charSequence = this.B;
            if (charSequence != null) {
                textView.setText(charSequence);
                textView.setVisibility(0);
            } else {
                p pVar = this.u;
                if (pVar != null) {
                    pVar.v();
                }
                textView.setVisibility(8);
            }
        }
    }

    public final void l(boolean z10) {
        boolean z11;
        byte[] bArr;
        p pVar = this.u;
        View view = this.f5255c;
        boolean z12 = false;
        ImageView imageView = this.f5258f;
        if (pVar != null && pVar.H(30) && !pVar.A().f4311a.isEmpty()) {
            if (z10 && !this.A && view != null) {
                view.setVisibility(0);
            }
            if (pVar.A().a(2)) {
                if (imageView != null) {
                    imageView.setImageResource(android.R.color.transparent);
                    imageView.setVisibility(4);
                    return;
                }
                return;
            }
            if (view != null) {
                view.setVisibility(0);
            }
            if (this.f5267x) {
                g.j(imageView);
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                if (pVar.H(18) && (bArr = pVar.Y().f4142r) != null) {
                    z12 = d(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
                }
                if (z12 || d(this.f5268y)) {
                    return;
                }
            }
            if (imageView != null) {
                imageView.setImageResource(android.R.color.transparent);
                imageView.setVisibility(4);
                return;
            }
            return;
        }
        if (!this.A) {
            if (imageView != null) {
                imageView.setImageResource(android.R.color.transparent);
                imageView.setVisibility(4);
            }
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    public final boolean m() {
        if (this.f5265v) {
            g.j(this.f5262r);
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final boolean onTrackballEvent(MotionEvent motionEvent) {
        if (m() && this.u != null) {
            c(true);
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        g();
        return super.performClick();
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.a aVar) {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.f5254b;
        g.j(aspectRatioFrameLayout);
        aspectRatioFrameLayout.setAspectRatioListener(aVar);
    }

    public void setControllerAutoShow(boolean z10) {
        this.D = z10;
    }

    public void setControllerHideDuringAds(boolean z10) {
        this.E = z10;
    }

    public void setControllerHideOnTouch(boolean z10) {
        g.j(this.f5262r);
        this.F = z10;
        j();
    }

    @Deprecated
    public void setControllerOnFullScreenModeChangedListener(c.InterfaceC0053c interfaceC0053c) {
        androidx.media3.ui.c cVar = this.f5262r;
        g.j(cVar);
        cVar.setOnFullScreenModeChangedListener(interfaceC0053c);
    }

    public void setControllerShowTimeoutMs(int i10) {
        androidx.media3.ui.c cVar = this.f5262r;
        g.j(cVar);
        this.C = i10;
        if (cVar.i()) {
            f(e());
        }
    }

    public void setControllerVisibilityListener(b bVar) {
        if (bVar != null) {
            setControllerVisibilityListener((c.l) null);
        }
    }

    public void setCustomErrorMessage(CharSequence charSequence) {
        boolean z10;
        if (this.f5261q != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        g.i(z10);
        this.B = charSequence;
        k();
    }

    public void setDefaultArtwork(Drawable drawable) {
        if (this.f5268y != drawable) {
            this.f5268y = drawable;
            l(false);
        }
    }

    public void setErrorMessageProvider(i<? super PlaybackException> iVar) {
        if (iVar != null) {
            k();
        }
    }

    public void setFullscreenButtonClickListener(c cVar) {
        androidx.media3.ui.c cVar2 = this.f5262r;
        g.j(cVar2);
        cVar2.setOnFullScreenModeChangedListener(this.f5253a);
    }

    public void setKeepContentOnPlayerReset(boolean z10) {
        if (this.A != z10) {
            this.A = z10;
            l(false);
        }
    }

    public void setPlayer(p pVar) {
        boolean z10;
        boolean z11;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            z10 = true;
        } else {
            z10 = false;
        }
        g.i(z10);
        if (pVar != null && pVar.Q() != Looper.getMainLooper()) {
            z11 = false;
        } else {
            z11 = true;
        }
        g.c(z11);
        p pVar2 = this.u;
        if (pVar2 == pVar) {
            return;
        }
        View view = this.f5256d;
        a aVar = this.f5253a;
        if (pVar2 != null) {
            pVar2.E(aVar);
            if (pVar2.H(27)) {
                if (view instanceof TextureView) {
                    pVar2.n((TextureView) view);
                } else if (view instanceof SurfaceView) {
                    pVar2.K((SurfaceView) view);
                }
            }
        }
        SubtitleView subtitleView = this.f5259i;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.u = pVar;
        boolean m4 = m();
        androidx.media3.ui.c cVar = this.f5262r;
        if (m4) {
            cVar.setPlayer(pVar);
        }
        i();
        k();
        l(true);
        if (pVar != null) {
            if (pVar.H(27)) {
                if (view instanceof TextureView) {
                    pVar.W((TextureView) view);
                } else if (view instanceof SurfaceView) {
                    pVar.s((SurfaceView) view);
                }
                h();
            }
            if (subtitleView != null && pVar.H(28)) {
                subtitleView.setCues(pVar.D().f7062a);
            }
            pVar.M(aVar);
            c(false);
            return;
        }
        if (cVar != null) {
            cVar.h();
        }
    }

    public void setRepeatToggleModes(int i10) {
        androidx.media3.ui.c cVar = this.f5262r;
        g.j(cVar);
        cVar.setRepeatToggleModes(i10);
    }

    public void setResizeMode(int i10) {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.f5254b;
        g.j(aspectRatioFrameLayout);
        aspectRatioFrameLayout.setResizeMode(i10);
    }

    public void setShowBuffering(int i10) {
        if (this.f5269z != i10) {
            this.f5269z = i10;
            i();
        }
    }

    public void setShowFastForwardButton(boolean z10) {
        androidx.media3.ui.c cVar = this.f5262r;
        g.j(cVar);
        cVar.setShowFastForwardButton(z10);
    }

    public void setShowMultiWindowTimeBar(boolean z10) {
        androidx.media3.ui.c cVar = this.f5262r;
        g.j(cVar);
        cVar.setShowMultiWindowTimeBar(z10);
    }

    public void setShowNextButton(boolean z10) {
        androidx.media3.ui.c cVar = this.f5262r;
        g.j(cVar);
        cVar.setShowNextButton(z10);
    }

    public void setShowPreviousButton(boolean z10) {
        androidx.media3.ui.c cVar = this.f5262r;
        g.j(cVar);
        cVar.setShowPreviousButton(z10);
    }

    public void setShowRewindButton(boolean z10) {
        androidx.media3.ui.c cVar = this.f5262r;
        g.j(cVar);
        cVar.setShowRewindButton(z10);
    }

    public void setShowShuffleButton(boolean z10) {
        androidx.media3.ui.c cVar = this.f5262r;
        g.j(cVar);
        cVar.setShowShuffleButton(z10);
    }

    public void setShowSubtitleButton(boolean z10) {
        androidx.media3.ui.c cVar = this.f5262r;
        g.j(cVar);
        cVar.setShowSubtitleButton(z10);
    }

    public void setShowVrButton(boolean z10) {
        androidx.media3.ui.c cVar = this.f5262r;
        g.j(cVar);
        cVar.setShowVrButton(z10);
    }

    public void setShutterBackgroundColor(int i10) {
        View view = this.f5255c;
        if (view != null) {
            view.setBackgroundColor(i10);
        }
    }

    public void setUseArtwork(boolean z10) {
        boolean z11;
        if (z10 && this.f5258f == null) {
            z11 = false;
        } else {
            z11 = true;
        }
        g.i(z11);
        if (this.f5267x != z10) {
            this.f5267x = z10;
            l(false);
        }
    }

    public void setUseController(boolean z10) {
        boolean z11;
        boolean z12 = false;
        androidx.media3.ui.c cVar = this.f5262r;
        if (z10 && cVar == null) {
            z11 = false;
        } else {
            z11 = true;
        }
        g.i(z11);
        if (z10 || hasOnClickListeners()) {
            z12 = true;
        }
        setClickable(z12);
        if (this.f5265v == z10) {
            return;
        }
        this.f5265v = z10;
        if (m()) {
            cVar.setPlayer(this.u);
        } else if (cVar != null) {
            cVar.h();
            cVar.setPlayer(null);
        }
        j();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        View view = this.f5256d;
        if (view instanceof SurfaceView) {
            view.setVisibility(i10);
        }
    }

    @Deprecated
    public void setControllerVisibilityListener(c.l lVar) {
        androidx.media3.ui.c cVar = this.f5262r;
        g.j(cVar);
        c.l lVar2 = this.f5266w;
        if (lVar2 == lVar) {
            return;
        }
        CopyOnWriteArrayList<c.l> copyOnWriteArrayList = cVar.f5328d;
        if (lVar2 != null) {
            copyOnWriteArrayList.remove(lVar2);
        }
        this.f5266w = lVar;
        if (lVar != null) {
            copyOnWriteArrayList.add(lVar);
            setControllerVisibilityListener((b) null);
        }
    }
}
