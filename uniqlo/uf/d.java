package uf;

import android.graphics.Point;
import android.view.View;

/* compiled from: FiamAnimator.java */
/* loaded from: classes2.dex */
public final class d {

    /* compiled from: FiamAnimator.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32510a;

        static {
            int[] iArr = new int[b.values().length];
            f32510a = iArr;
            try {
                iArr[b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32510a[b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32510a[b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f32510a[b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: FiamAnimator.java */
    /* loaded from: classes2.dex */
    public enum b {
        LEFT,
        RIGHT,
        TOP,
        BOTTOM;

        /* JADX INFO: Access modifiers changed from: private */
        public static Point getPoint(b bVar, View view) {
            view.measure(-2, -2);
            int i10 = a.f32510a[bVar.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            return new Point(0, view.getMeasuredHeight() * (-1));
                        }
                        return new Point(0, view.getMeasuredHeight() * 1);
                    }
                    return new Point(0, view.getMeasuredHeight() * (-1));
                }
                return new Point(view.getMeasuredWidth() * 1, 0);
            }
            return new Point(view.getMeasuredWidth() * (-1), 0);
        }
    }
}
