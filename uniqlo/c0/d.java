package c0;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import c0.e;
import d0.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import v0.s;

/* compiled from: MotionLayout.java */
/* loaded from: classes.dex */
public final class d extends ConstraintLayout implements s {
    public static final /* synthetic */ int S = 0;
    public int A;
    public int B;
    public float C;
    public float D;
    public long E;
    public float F;
    public InterfaceC0080d G;
    public c0.b H;
    public boolean I;
    public ArrayList<c0.c> J;
    public ArrayList<c0.c> K;
    public CopyOnWriteArrayList<InterfaceC0080d> L;
    public int M;
    public float N;
    public boolean O;
    public c P;
    public boolean Q;
    public e R;

    /* renamed from: y, reason: collision with root package name */
    public float f7016y;

    /* renamed from: z, reason: collision with root package name */
    public int f7017z;

    /* compiled from: MotionLayout.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            d.this.P.a();
        }
    }

    /* compiled from: MotionLayout.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7019a;

        static {
            int[] iArr = new int[e.values().length];
            f7019a = iArr;
            try {
                iArr[e.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7019a[e.SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7019a[e.MOVING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7019a[e.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: MotionLayout.java */
    /* loaded from: classes.dex */
    public class c {

        /* renamed from: a, reason: collision with root package name */
        public float f7020a = Float.NaN;

        /* renamed from: b, reason: collision with root package name */
        public float f7021b = Float.NaN;

        /* renamed from: c, reason: collision with root package name */
        public int f7022c = -1;

        /* renamed from: d, reason: collision with root package name */
        public int f7023d = -1;

        public c() {
        }

        public final void a() {
            androidx.constraintlayout.widget.c cVar;
            a.C0155a c0155a;
            androidx.constraintlayout.widget.c cVar2;
            int i10 = this.f7022c;
            d dVar = d.this;
            if (i10 != -1 || this.f7023d != -1) {
                if (i10 == -1) {
                    dVar.s(this.f7023d);
                } else {
                    int i11 = this.f7023d;
                    if (i11 == -1) {
                        dVar.getClass();
                        dVar.setState(e.SETUP);
                        dVar.A = i10;
                        dVar.f7017z = -1;
                        dVar.B = -1;
                        d0.a aVar = dVar.f2802s;
                        if (aVar != null) {
                            float f10 = -1;
                            int i12 = aVar.f11283b;
                            SparseArray<a.C0155a> sparseArray = aVar.f11285d;
                            int i13 = 0;
                            ConstraintLayout constraintLayout = aVar.f11282a;
                            if (i12 == i10) {
                                if (i10 == -1) {
                                    c0155a = sparseArray.valueAt(0);
                                } else {
                                    c0155a = sparseArray.get(i12);
                                }
                                int i14 = aVar.f11284c;
                                if (i14 == -1 || !c0155a.f11288b.get(i14).a(f10, f10)) {
                                    while (true) {
                                        ArrayList<a.b> arrayList = c0155a.f11288b;
                                        if (i13 < arrayList.size()) {
                                            if (arrayList.get(i13).a(f10, f10)) {
                                                break;
                                            } else {
                                                i13++;
                                            }
                                        } else {
                                            i13 = -1;
                                            break;
                                        }
                                    }
                                    if (aVar.f11284c != i13) {
                                        ArrayList<a.b> arrayList2 = c0155a.f11288b;
                                        if (i13 == -1) {
                                            cVar2 = null;
                                        } else {
                                            cVar2 = arrayList2.get(i13).f11296f;
                                        }
                                        if (i13 != -1) {
                                            int i15 = arrayList2.get(i13).f11295e;
                                        }
                                        if (cVar2 != null) {
                                            aVar.f11284c = i13;
                                            cVar2.a(constraintLayout);
                                        }
                                    }
                                }
                            } else {
                                aVar.f11283b = i10;
                                a.C0155a c0155a2 = sparseArray.get(i10);
                                while (true) {
                                    ArrayList<a.b> arrayList3 = c0155a2.f11288b;
                                    if (i13 < arrayList3.size()) {
                                        if (arrayList3.get(i13).a(f10, f10)) {
                                            break;
                                        } else {
                                            i13++;
                                        }
                                    } else {
                                        i13 = -1;
                                        break;
                                    }
                                }
                                ArrayList<a.b> arrayList4 = c0155a2.f11288b;
                                if (i13 == -1) {
                                    cVar = c0155a2.f11290d;
                                } else {
                                    cVar = arrayList4.get(i13).f11296f;
                                }
                                if (i13 != -1) {
                                    int i16 = arrayList4.get(i13).f11295e;
                                }
                                if (cVar == null) {
                                    Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i10 + ", dim =-1.0, -1.0");
                                } else {
                                    aVar.f11284c = i13;
                                    cVar.a(constraintLayout);
                                }
                            }
                        }
                    } else {
                        dVar.r(i10, i11);
                    }
                }
                dVar.setState(e.SETUP);
            }
            if (Float.isNaN(this.f7021b)) {
                if (Float.isNaN(this.f7020a)) {
                    return;
                }
                dVar.setProgress(this.f7020a);
            } else {
                dVar.q(this.f7020a, this.f7021b);
                this.f7020a = Float.NaN;
                this.f7021b = Float.NaN;
                this.f7022c = -1;
                this.f7023d = -1;
            }
        }
    }

    /* compiled from: MotionLayout.java */
    /* renamed from: c0.d$d, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0080d {
        void a();

        void b();
    }

    /* compiled from: MotionLayout.java */
    /* loaded from: classes.dex */
    public enum e {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z10;
        int i10;
        if (this.E == -1) {
            this.E = getNanoTime();
        }
        float f10 = this.D;
        if (f10 > 0.0f && f10 < 1.0f) {
            this.A = -1;
        }
        boolean z11 = true;
        boolean z12 = false;
        if (this.I) {
            float signum = Math.signum(this.F - f10);
            long nanoTime = getNanoTime();
            float f11 = ((((float) (nanoTime - this.E)) * signum) * 1.0E-9f) / 0.0f;
            float f12 = this.D + f11;
            if ((signum > 0.0f && f12 >= this.F) || (signum <= 0.0f && f12 <= this.F)) {
                f12 = this.F;
            }
            this.D = f12;
            this.C = f12;
            this.E = nanoTime;
            this.f7016y = f11;
            if (Math.abs(f11) > 1.0E-5f) {
                setState(e.MOVING);
            }
            if ((signum > 0.0f && f12 >= this.F) || (signum <= 0.0f && f12 <= this.F)) {
                f12 = this.F;
            }
            if (f12 >= 1.0f || f12 <= 0.0f) {
                setState(e.FINISHED);
            }
            int childCount = getChildCount();
            this.I = false;
            getNanoTime();
            if (childCount <= 0) {
                if ((signum > 0.0f && f12 >= this.F) || (signum <= 0.0f && f12 <= this.F)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!this.I && z10) {
                    setState(e.FINISHED);
                }
                boolean z13 = (!z10) | this.I;
                this.I = z13;
                if (f12 <= 0.0f && (i10 = this.f7017z) != -1 && this.A != i10) {
                    this.A = i10;
                    throw null;
                }
                if (f12 >= 1.0d) {
                    int i11 = this.A;
                    int i12 = this.B;
                    if (i11 != i12) {
                        this.A = i12;
                        throw null;
                    }
                }
                if (!z13) {
                    if ((signum > 0.0f && f12 == 1.0f) || (signum < 0.0f && f12 == 0.0f)) {
                        setState(e.FINISHED);
                    }
                } else {
                    invalidate();
                }
            } else {
                getChildAt(0);
                throw null;
            }
        }
        float f13 = this.D;
        if (f13 >= 1.0f) {
            int i13 = this.A;
            int i14 = this.B;
            if (i13 == i14) {
                z11 = false;
            }
            this.A = i14;
        } else {
            if (f13 <= 0.0f) {
                int i15 = this.A;
                int i16 = this.f7017z;
                if (i15 == i16) {
                    z11 = false;
                }
                this.A = i16;
            }
            if (z12 && !this.O) {
                requestLayout();
            }
            this.C = this.D;
            super.dispatchDraw(canvas);
        }
        z12 = z11;
        if (z12) {
            requestLayout();
        }
        this.C = this.D;
        super.dispatchDraw(canvas);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public final void e(int i10) {
        this.f2802s = null;
    }

    public int[] getConstraintSetIds() {
        return null;
    }

    public int getCurrentState() {
        return this.A;
    }

    public ArrayList<e.a> getDefinedTransitions() {
        return null;
    }

    public c0.b getDesignTool() {
        if (this.H == null) {
            this.H = new c0.b();
        }
        return this.H;
    }

    public int getEndState() {
        return this.B;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.D;
    }

    public c0.e getScene() {
        return null;
    }

    public int getStartState() {
        return this.f7017z;
    }

    public float getTargetPosition() {
        return this.F;
    }

    public Bundle getTransitionState() {
        if (this.P == null) {
            this.P = new c();
        }
        c cVar = this.P;
        d dVar = d.this;
        cVar.f7023d = dVar.B;
        cVar.f7022c = dVar.f7017z;
        cVar.f7021b = dVar.getVelocity();
        cVar.f7020a = dVar.getProgress();
        c cVar2 = this.P;
        cVar2.getClass();
        Bundle bundle = new Bundle();
        bundle.putFloat("motion.progress", cVar2.f7020a);
        bundle.putFloat("motion.velocity", cVar2.f7021b);
        bundle.putInt("motion.StartState", cVar2.f7022c);
        bundle.putInt("motion.EndState", cVar2.f7023d);
        return bundle;
    }

    public long getTransitionTimeMs() {
        return 0.0f;
    }

    public float getVelocity() {
        return this.f7016y;
    }

    public final void i() {
        CopyOnWriteArrayList<InterfaceC0080d> copyOnWriteArrayList;
        if ((this.G != null || ((copyOnWriteArrayList = this.L) != null && !copyOnWriteArrayList.isEmpty())) && this.N != this.C) {
            if (this.M != -1) {
                InterfaceC0080d interfaceC0080d = this.G;
                if (interfaceC0080d != null) {
                    interfaceC0080d.b();
                }
                CopyOnWriteArrayList<InterfaceC0080d> copyOnWriteArrayList2 = this.L;
                if (copyOnWriteArrayList2 != null) {
                    Iterator<InterfaceC0080d> it = copyOnWriteArrayList2.iterator();
                    while (it.hasNext()) {
                        it.next().b();
                    }
                }
            }
            this.M = -1;
            this.N = this.C;
            InterfaceC0080d interfaceC0080d2 = this.G;
            if (interfaceC0080d2 != null) {
                interfaceC0080d2.a();
            }
            CopyOnWriteArrayList<InterfaceC0080d> copyOnWriteArrayList3 = this.L;
            if (copyOnWriteArrayList3 != null) {
                Iterator<InterfaceC0080d> it2 = copyOnWriteArrayList3.iterator();
                while (it2.hasNext()) {
                    it2.next().a();
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return super.isAttachedToWindow();
    }

    @Override // v0.s
    public final void j(@NonNull View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (i10 != 0 || i11 != 0) {
            iArr[0] = iArr[0] + i12;
            iArr[1] = iArr[1] + i13;
        }
    }

    @Override // v0.r
    public final boolean l(@NonNull View view, @NonNull View view2, int i10, int i11) {
        return false;
    }

    @Override // v0.r
    public final void m(@NonNull View view, @NonNull View view2, int i10, int i11) {
        getNanoTime();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            display.getRotation();
        }
        c cVar = this.P;
        if (cVar != null) {
            if (this.Q) {
                post(new a());
            } else {
                cVar.a();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        this.O = true;
        try {
            super.onLayout(z10, i10, i11, i12, i13);
        } finally {
            this.O = false;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(@NonNull View view, float f10, float f11, boolean z10) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(@NonNull View view, float f10, float f11) {
        return false;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof c0.c) {
            c0.c cVar = (c0.c) view;
            if (this.L == null) {
                this.L = new CopyOnWriteArrayList<>();
            }
            this.L.add(cVar);
            if (cVar.f7012q) {
                if (this.J == null) {
                    this.J = new ArrayList<>();
                }
                this.J.add(cVar);
            }
            if (cVar.f7013r) {
                if (this.K == null) {
                    this.K = new ArrayList<>();
                }
                this.K.add(cVar);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<c0.c> arrayList = this.J;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<c0.c> arrayList2 = this.K;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    public final void p() {
        CopyOnWriteArrayList<InterfaceC0080d> copyOnWriteArrayList;
        if ((this.G == null && ((copyOnWriteArrayList = this.L) == null || copyOnWriteArrayList.isEmpty())) || this.M != -1) {
            if (this.G == null) {
                CopyOnWriteArrayList<InterfaceC0080d> copyOnWriteArrayList2 = this.L;
                if (copyOnWriteArrayList2 == null || copyOnWriteArrayList2.isEmpty()) {
                    return;
                } else {
                    throw null;
                }
            }
            throw null;
        }
        this.M = this.A;
        throw null;
    }

    public final void q(float f10, float f11) {
        if (!super.isAttachedToWindow()) {
            if (this.P == null) {
                this.P = new c();
            }
            c cVar = this.P;
            cVar.f7020a = f10;
            cVar.f7021b = f11;
            return;
        }
        setProgress(f10);
        setState(e.MOVING);
        this.f7016y = f11;
    }

    public final void r(int i10, int i11) {
        if (!super.isAttachedToWindow()) {
            if (this.P == null) {
                this.P = new c();
            }
            c cVar = this.P;
            cVar.f7022c = i10;
            cVar.f7023d = i11;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        int i10 = this.A;
        super.requestLayout();
    }

    public final void s(int i10) {
        if (!super.isAttachedToWindow()) {
            if (this.P == null) {
                this.P = new c();
            }
            this.P.f7023d = i10;
            return;
        }
        int i11 = this.A;
        if (i11 != i10 && this.f7017z != i10 && this.B != i10) {
            this.B = i10;
            if (i11 != -1) {
                r(i11, i10);
                this.D = 0.0f;
                return;
            }
            this.F = 1.0f;
            this.C = 0.0f;
            this.D = 0.0f;
            this.E = getNanoTime();
            getNanoTime();
            throw null;
        }
    }

    public void setDebugMode(int i10) {
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z10) {
        this.Q = z10;
    }

    public void setInterpolatedProgress(float f10) {
        setProgress(f10);
    }

    public void setOnHide(float f10) {
        ArrayList<c0.c> arrayList = this.K;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.K.get(i10).setProgress(f10);
            }
        }
    }

    public void setOnShow(float f10) {
        ArrayList<c0.c> arrayList = this.J;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.J.get(i10).setProgress(f10);
            }
        }
    }

    public void setProgress(float f10) {
        if (f10 < 0.0f || f10 > 1.0f) {
            Log.w("MotionLayout", "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!super.isAttachedToWindow()) {
            if (this.P == null) {
                this.P = new c();
            }
            this.P.f7020a = f10;
            return;
        }
        if (f10 <= 0.0f) {
            if (this.D == 1.0f && this.A == this.B) {
                setState(e.MOVING);
            }
            this.A = this.f7017z;
            if (this.D == 0.0f) {
                setState(e.FINISHED);
                return;
            }
            return;
        }
        if (f10 >= 1.0f) {
            if (this.D == 0.0f && this.A == this.f7017z) {
                setState(e.MOVING);
            }
            this.A = this.B;
            if (this.D == 1.0f) {
                setState(e.FINISHED);
                return;
            }
            return;
        }
        this.A = -1;
        setState(e.MOVING);
    }

    public void setScene(c0.e eVar) {
        d();
        throw null;
    }

    public void setStartState(int i10) {
        if (!super.isAttachedToWindow()) {
            if (this.P == null) {
                this.P = new c();
            }
            c cVar = this.P;
            cVar.f7022c = i10;
            cVar.f7023d = i10;
            return;
        }
        this.A = i10;
    }

    public void setState(e eVar) {
        e eVar2 = e.FINISHED;
        if (eVar == eVar2 && this.A == -1) {
            return;
        }
        e eVar3 = this.R;
        this.R = eVar;
        e eVar4 = e.MOVING;
        if (eVar3 == eVar4 && eVar == eVar4) {
            i();
        }
        int i10 = b.f7019a[eVar3.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 == 3 && eVar == eVar2) {
                p();
                return;
            }
            return;
        }
        if (eVar == eVar4) {
            i();
        }
        if (eVar == eVar2) {
            p();
        }
    }

    public void setTransition(int i10) {
    }

    public void setTransitionDuration(int i10) {
        Log.e("MotionLayout", "MotionScene not defined");
    }

    public void setTransitionListener(InterfaceC0080d interfaceC0080d) {
        this.G = interfaceC0080d;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.P == null) {
            this.P = new c();
        }
        c cVar = this.P;
        cVar.getClass();
        cVar.f7020a = bundle.getFloat("motion.progress");
        cVar.f7021b = bundle.getFloat("motion.velocity");
        cVar.f7022c = bundle.getInt("motion.StartState");
        cVar.f7023d = bundle.getInt("motion.EndState");
        if (super.isAttachedToWindow()) {
            this.P.a();
        }
    }

    @Override // android.view.View
    public final String toString() {
        Context context = getContext();
        return c0.a.a(context, this.f7017z) + "->" + c0.a.a(context, this.B) + " (pos:" + this.D + " Dpos/Dt:" + this.f7016y;
    }

    public void setTransition(e.a aVar) {
        throw null;
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i10) {
    }

    public void setInteractionEnabled(boolean z10) {
    }

    @Override // v0.r
    public final void n(@NonNull View view, int i10) {
    }

    @Override // v0.r
    public final void o(@NonNull View view, int i10, int i11, @NonNull int[] iArr, int i12) {
    }

    @Override // v0.r
    public final void k(@NonNull View view, int i10, int i11, int i12, int i13, int i14) {
    }
}
