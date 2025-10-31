package f4;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class m implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13522a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f13523b;

    public /* synthetic */ m(q qVar, int i10) {
        this.f13522a = i10;
        this.f13523b = qVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ViewGroup viewGroup;
        int i10 = this.f13522a;
        q qVar = this.f13523b;
        switch (i10) {
            case 0:
                qVar.f13541n.start();
                return;
            default:
                ViewGroup viewGroup2 = qVar.f13534f;
                if (viewGroup2 != null && (viewGroup = qVar.f13535g) != null) {
                    androidx.media3.ui.c cVar = qVar.f13529a;
                    int width = (cVar.getWidth() - cVar.getPaddingLeft()) - cVar.getPaddingRight();
                    while (true) {
                        if (viewGroup.getChildCount() > 1) {
                            int childCount = viewGroup.getChildCount() - 2;
                            View childAt = viewGroup.getChildAt(childCount);
                            viewGroup.removeViewAt(childCount);
                            viewGroup2.addView(childAt, 0);
                        } else {
                            View view = qVar.f13538k;
                            if (view != null) {
                                view.setVisibility(8);
                            }
                            int d5 = q.d(qVar.f13536i);
                            int childCount2 = viewGroup2.getChildCount() - 1;
                            for (int i11 = 0; i11 < childCount2; i11++) {
                                d5 += q.d(viewGroup2.getChildAt(i11));
                            }
                            if (d5 > width) {
                                if (view != null) {
                                    view.setVisibility(0);
                                    d5 += q.d(view);
                                }
                                ArrayList arrayList = new ArrayList();
                                for (int i12 = 0; i12 < childCount2; i12++) {
                                    View childAt2 = viewGroup2.getChildAt(i12);
                                    d5 -= q.d(childAt2);
                                    arrayList.add(childAt2);
                                    if (d5 <= width) {
                                        if (arrayList.isEmpty()) {
                                            viewGroup2.removeViews(0, arrayList.size());
                                            for (int i13 = 0; i13 < arrayList.size(); i13++) {
                                                viewGroup.addView((View) arrayList.get(i13), viewGroup.getChildCount() - 1);
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                }
                            } else {
                                ViewGroup viewGroup3 = qVar.h;
                                if (viewGroup3 != null && viewGroup3.getVisibility() == 0) {
                                    ValueAnimator valueAnimator = qVar.f13545r;
                                    if (!valueAnimator.isStarted()) {
                                        qVar.f13544q.cancel();
                                        valueAnimator.start();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                    }
                } else {
                    return;
                }
                break;
        }
    }
}
