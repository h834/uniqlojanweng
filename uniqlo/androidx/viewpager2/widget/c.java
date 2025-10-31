package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: ScrollEventAdapter.java */
/* loaded from: classes.dex */
public final class c extends RecyclerView.s {

    /* renamed from: a, reason: collision with root package name */
    public ViewPager2.e f5940a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final ViewPager2 f5941b;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final RecyclerView f5942c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayoutManager f5943d;

    /* renamed from: e, reason: collision with root package name */
    public int f5944e;

    /* renamed from: f, reason: collision with root package name */
    public int f5945f;

    /* renamed from: g, reason: collision with root package name */
    public final a f5946g;
    public int h;

    /* renamed from: i, reason: collision with root package name */
    public int f5947i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f5948j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f5949k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f5950l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5951m;

    /* compiled from: ScrollEventAdapter.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public int f5952a;

        /* renamed from: b, reason: collision with root package name */
        public float f5953b;

        /* renamed from: c, reason: collision with root package name */
        public int f5954c;
    }

    public c(@NonNull ViewPager2 viewPager2) {
        this.f5941b = viewPager2;
        ViewPager2.i iVar = viewPager2.f5918r;
        this.f5942c = iVar;
        this.f5943d = (LinearLayoutManager) iVar.getLayoutManager();
        this.f5946g = new a();
        d();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void a(int i10, @NonNull RecyclerView recyclerView) {
        boolean z10;
        boolean z11;
        ViewPager2.e eVar;
        ViewPager2.e eVar2;
        int i11 = this.f5944e;
        boolean z12 = true;
        if ((i11 != 1 || this.f5945f != 1) && i10 == 1) {
            this.f5951m = false;
            this.f5944e = 1;
            int i12 = this.f5947i;
            if (i12 != -1) {
                this.h = i12;
                this.f5947i = -1;
            } else if (this.h == -1) {
                this.h = this.f5943d.Z0();
            }
            c(1);
            return;
        }
        if (i11 != 1 && i11 != 4) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10 && i10 == 2) {
            if (this.f5949k) {
                c(2);
                this.f5948j = true;
                return;
            }
            return;
        }
        if (i11 != 1 && i11 != 4) {
            z11 = false;
        } else {
            z11 = true;
        }
        a aVar = this.f5946g;
        if (z11 && i10 == 0) {
            e();
            if (!this.f5949k) {
                int i13 = aVar.f5952a;
                if (i13 != -1 && (eVar2 = this.f5940a) != null) {
                    eVar2.b(0.0f, i13, 0);
                }
            } else if (aVar.f5954c == 0) {
                int i14 = this.h;
                int i15 = aVar.f5952a;
                if (i14 != i15 && (eVar = this.f5940a) != null) {
                    eVar.c(i15);
                }
            } else {
                z12 = false;
            }
            if (z12) {
                c(0);
                d();
            }
        }
        if (this.f5944e == 2 && i10 == 0 && this.f5950l) {
            e();
            if (aVar.f5954c == 0) {
                int i16 = this.f5947i;
                int i17 = aVar.f5952a;
                if (i16 != i17) {
                    if (i17 == -1) {
                        i17 = 0;
                    }
                    ViewPager2.e eVar3 = this.f5940a;
                    if (eVar3 != null) {
                        eVar3.c(i17);
                    }
                }
                c(0);
                d();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if (r7 == r8) goto L17;
     */
    @Override // androidx.recyclerview.widget.RecyclerView.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(@NonNull RecyclerView recyclerView, int i10, int i11) {
        boolean z10;
        int i12;
        ViewPager2.e eVar;
        boolean z11;
        boolean z12;
        this.f5949k = true;
        e();
        boolean z13 = this.f5948j;
        a aVar = this.f5946g;
        if (z13) {
            this.f5948j = false;
            if (i11 <= 0) {
                if (i11 == 0) {
                    if (i10 < 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (this.f5941b.f5915i.M() == 1) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                }
                z10 = false;
                if (!z10 && aVar.f5954c != 0) {
                    i12 = aVar.f5952a + 1;
                } else {
                    i12 = aVar.f5952a;
                }
                this.f5947i = i12;
                if (this.h != i12 && (eVar = this.f5940a) != null) {
                    eVar.c(i12);
                }
            }
            z10 = true;
            if (!z10) {
            }
            i12 = aVar.f5952a;
            this.f5947i = i12;
            if (this.h != i12) {
                eVar.c(i12);
            }
        } else if (this.f5944e == 0) {
            int i13 = aVar.f5952a;
            if (i13 == -1) {
                i13 = 0;
            }
            ViewPager2.e eVar2 = this.f5940a;
            if (eVar2 != null) {
                eVar2.c(i13);
            }
        }
        int i14 = aVar.f5952a;
        if (i14 == -1) {
            i14 = 0;
        }
        float f10 = aVar.f5953b;
        int i15 = aVar.f5954c;
        ViewPager2.e eVar3 = this.f5940a;
        if (eVar3 != null) {
            eVar3.b(f10, i14, i15);
        }
        int i16 = aVar.f5952a;
        int i17 = this.f5947i;
        if ((i16 == i17 || i17 == -1) && aVar.f5954c == 0 && this.f5945f != 1) {
            c(0);
            d();
        }
    }

    public final void c(int i10) {
        if ((this.f5944e == 3 && this.f5945f == 0) || this.f5945f == i10) {
            return;
        }
        this.f5945f = i10;
        ViewPager2.e eVar = this.f5940a;
        if (eVar != null) {
            eVar.a(i10);
        }
    }

    public final void d() {
        this.f5944e = 0;
        this.f5945f = 0;
        a aVar = this.f5946g;
        aVar.f5952a = -1;
        aVar.f5953b = 0.0f;
        aVar.f5954c = 0;
        this.h = -1;
        this.f5947i = -1;
        this.f5948j = false;
        this.f5949k = false;
        this.f5951m = false;
        this.f5950l = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0123, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x011e, code lost:
    
        if (r5[r1 - 1][1] >= r6) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e() {
        boolean z10;
        int top;
        boolean z11;
        boolean z12;
        boolean z13;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int top2;
        int i10;
        int bottom;
        int i11;
        boolean z14;
        LinearLayoutManager linearLayoutManager = this.f5943d;
        int Z0 = linearLayoutManager.Z0();
        a aVar = this.f5946g;
        aVar.f5952a = Z0;
        float f10 = 0.0f;
        if (Z0 == -1) {
            aVar.f5952a = -1;
            aVar.f5953b = 0.0f;
            aVar.f5954c = 0;
            return;
        }
        View B = linearLayoutManager.B(Z0);
        if (B == null) {
            aVar.f5952a = -1;
            aVar.f5953b = 0.0f;
            aVar.f5954c = 0;
            return;
        }
        int N = RecyclerView.n.N(B);
        int Q = RecyclerView.n.Q(B);
        int S = RecyclerView.n.S(B);
        int F = RecyclerView.n.F(B);
        ViewGroup.LayoutParams layoutParams = B.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            N += marginLayoutParams2.leftMargin;
            Q += marginLayoutParams2.rightMargin;
            S += marginLayoutParams2.topMargin;
            F += marginLayoutParams2.bottomMargin;
        }
        int height = B.getHeight() + S + F;
        int width = B.getWidth() + N + Q;
        if (linearLayoutManager.f5440x == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        RecyclerView recyclerView = this.f5942c;
        if (z10) {
            top = (B.getLeft() - N) - recyclerView.getPaddingLeft();
            if (this.f5941b.f5915i.M() == 1) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (z14) {
                top = -top;
            }
            height = width;
        } else {
            top = (B.getTop() - S) - recyclerView.getPaddingTop();
        }
        int i12 = -top;
        aVar.f5954c = i12;
        if (i12 < 0) {
            int H = linearLayoutManager.H();
            if (H != 0) {
                if (linearLayoutManager.f5440x == 0) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, H, 2);
                for (int i13 = 0; i13 < H; i13++) {
                    View G = linearLayoutManager.G(i13);
                    if (G != null) {
                        ViewGroup.LayoutParams layoutParams2 = G.getLayoutParams();
                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                        } else {
                            marginLayoutParams = f5.b.f13589a;
                        }
                        int[] iArr2 = iArr[i13];
                        if (z13) {
                            top2 = G.getLeft();
                            i10 = marginLayoutParams.leftMargin;
                        } else {
                            top2 = G.getTop();
                            i10 = marginLayoutParams.topMargin;
                        }
                        iArr2[0] = top2 - i10;
                        int[] iArr3 = iArr[i13];
                        if (z13) {
                            bottom = G.getRight();
                            i11 = marginLayoutParams.rightMargin;
                        } else {
                            bottom = G.getBottom();
                            i11 = marginLayoutParams.bottomMargin;
                        }
                        iArr3[1] = bottom + i11;
                    } else {
                        throw new IllegalStateException("null view contained in the view hierarchy");
                    }
                }
                Arrays.sort(iArr, new f5.a());
                int i14 = 1;
                while (true) {
                    if (i14 < H) {
                        if (iArr[i14 - 1][1] != iArr[i14][0]) {
                            break;
                        } else {
                            i14++;
                        }
                    } else {
                        int[] iArr4 = iArr[0];
                        int i15 = iArr4[1];
                        int i16 = iArr4[0];
                        int i17 = i15 - i16;
                        if (i16 <= 0) {
                        }
                    }
                }
            }
            boolean z15 = true;
            if (!z15 || linearLayoutManager.H() <= 1) {
                int H2 = linearLayoutManager.H();
                int i18 = 0;
                while (true) {
                    if (i18 < H2) {
                        if (f5.b.a(linearLayoutManager.G(i18))) {
                            z11 = true;
                            break;
                        }
                        i18++;
                    } else {
                        z11 = false;
                        break;
                    }
                }
                if (z11) {
                    z12 = true;
                    if (!z12) {
                        throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                    }
                    throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(aVar.f5954c)));
                }
            }
            z12 = false;
            if (!z12) {
            }
        } else {
            if (height != 0) {
                f10 = i12 / height;
            }
            aVar.f5953b = f10;
        }
    }
}
