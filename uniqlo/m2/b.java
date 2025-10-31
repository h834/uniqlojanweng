package m2;

import ag.i;
import aj.a;
import aj.h;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.media3.exoplayer.drm.b;
import com.skydoves.balloon.radius.RadiusLayout;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import n4.l;
import n4.m;
import rt.h;
import v0.e0;
import v0.p0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23051a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23052b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23053c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f23054d;

    public /* synthetic */ b(int i10, Object obj, Object obj2, Object obj3) {
        this.f23051a = i10;
        this.f23052b = obj;
        this.f23053c = obj2;
        this.f23054d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f23051a;
        Object obj = this.f23054d;
        Object obj2 = this.f23053c;
        Object obj3 = this.f23052b;
        switch (i10) {
            case 0:
                b.a aVar = (b.a) obj3;
                ((androidx.media3.exoplayer.drm.b) obj2).o0(aVar.f4653a, aVar.f4654b, (Exception) obj);
                return;
            case 1:
                l this$0 = (l) obj3;
                r4.e query = (r4.e) obj2;
                m queryInterceptorProgram = (m) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(query, "$query");
                Intrinsics.checkNotNullParameter(queryInterceptorProgram, "$queryInterceptorProgram");
                this$0.getClass();
                query.h();
                queryInterceptorProgram.getClass();
                throw null;
            case 2:
                ((i.c) obj3).getClass();
                throw null;
            case 3:
                aj.h this$02 = (aj.h) obj3;
                View anchor = (View) obj2;
                AppCompatImageView this_with = (AppCompatImageView) obj;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Intrinsics.checkNotNullParameter(anchor, "$anchor");
                Intrinsics.checkNotNullParameter(this_with, "$this_with");
                this$02.getClass();
                h.a aVar2 = this$02.f1032b;
                int i11 = 0;
                if (aVar2.f1051m != aj.b.ALIGN_FIXED) {
                    Rect rect = new Rect();
                    anchor.getGlobalVisibleRect(rect);
                    int[] iArr = {0, 0};
                    this$02.f1034d.getContentView().getLocationOnScreen(iArr);
                    aj.a aVar3 = aVar2.f1052n;
                    aj.a aVar4 = aj.a.TOP;
                    if (aVar3 == aVar4 && iArr[1] < rect.bottom) {
                        aVar2.a(aj.a.BOTTOM);
                    } else if (aVar3 == aj.a.BOTTOM && iArr[1] > rect.top) {
                        aVar2.a(aVar4);
                    }
                    aj.a aVar5 = aVar2.f1052n;
                    aj.a aVar6 = aj.a.START;
                    if (aVar5 == aVar6 && iArr[0] < rect.right) {
                        aVar2.a(aj.a.END);
                    } else if (aVar5 == aj.a.END && iArr[0] > rect.left) {
                        aVar2.a(aVar6);
                    }
                    this$02.s();
                }
                a.C0015a c0015a = aj.a.Companion;
                aj.a aVar7 = aVar2.f1052n;
                c0015a.getClass();
                Intrinsics.checkNotNullParameter(aVar7, "<this>");
                if (aVar2.Q) {
                    int i12 = a.C0015a.C0016a.f1023a[aVar7.ordinal()];
                    if (i12 != 1) {
                        if (i12 == 2) {
                            aVar7 = aj.a.START;
                        }
                    } else {
                        aVar7 = aj.a.END;
                    }
                }
                int i13 = h.c.f1064a[aVar7.ordinal()];
                bj.a aVar8 = this$02.f1033c;
                if (i13 != 1) {
                    if (i13 != 2) {
                        if (i13 != 3) {
                            if (i13 == 4) {
                                this_with.setRotation(90.0f);
                                float x10 = aVar8.f6831d.getX();
                                RadiusLayout radiusLayout = aVar8.f6831d;
                                this_with.setX((x10 + radiusLayout.getWidth()) - 1);
                                this_with.setY(this$02.m(anchor));
                                radiusLayout.getWidth();
                                this_with.getY();
                                aVar2.getClass();
                                this_with.setForeground(null);
                            }
                        } else {
                            this_with.setRotation(-90.0f);
                            this_with.setX((aVar8.f6831d.getX() - aVar2.f1048j) + 1);
                            this_with.setY(this$02.m(anchor));
                            this_with.getY();
                            aVar2.getClass();
                            this_with.setForeground(null);
                        }
                    } else {
                        this_with.setRotation(0.0f);
                        this_with.setX(this$02.k(anchor));
                        this_with.setY((aVar8.f6831d.getY() - aVar2.f1048j) + 1);
                        this_with.getX();
                        aVar2.getClass();
                        this_with.setForeground(null);
                    }
                } else {
                    this_with.setRotation(180.0f);
                    this_with.setX(this$02.k(anchor));
                    float y10 = aVar8.f6831d.getY();
                    RadiusLayout radiusLayout2 = aVar8.f6831d;
                    this_with.setY((y10 + radiusLayout2.getHeight()) - 1);
                    WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                    e0.i.s(this_with, 0.0f);
                    this_with.getX();
                    radiusLayout2.getHeight();
                    aVar2.getClass();
                    this_with.setForeground(null);
                }
                boolean z10 = aVar2.h;
                Intrinsics.checkNotNullParameter(this_with, "<this>");
                if (!z10) {
                    i11 = 8;
                }
                this_with.setVisibility(i11);
                return;
            default:
                ((rt.d) obj2).b(h.a.this, (Throwable) obj);
                return;
        }
    }
}
