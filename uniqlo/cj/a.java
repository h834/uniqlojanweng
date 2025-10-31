package cj;

import a7.g;
import aj.s;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TextViewExtension.kt */
/* loaded from: classes2.dex */
public final class a {

    /* compiled from: TextViewExtension.kt */
    /* renamed from: cj.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public /* synthetic */ class C0088a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7440a;

        static {
            int[] iArr = new int[s.values().length];
            try {
                iArr[s.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[s.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[s.BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[s.END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f7440a = iArr;
        }
    }

    public static final void a(TextView textView, fj.a vectorTextViewParams) {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(vectorTextViewParams, "vectorTextViewParams");
        Integer num = vectorTextViewParams.f13999m;
        Drawable drawable4 = null;
        Integer num2 = vectorTextViewParams.f14004r;
        if (num == null) {
            Integer num3 = vectorTextViewParams.f14003q;
            if (num3 != null) {
                num = Integer.valueOf(textView.getContext().getResources().getDimensionPixelSize(num3.intValue()));
            } else {
                num = null;
            }
            if (num == null) {
                if (num2 != null) {
                    num = Integer.valueOf(textView.getContext().getResources().getDimensionPixelSize(num2.intValue()));
                } else {
                    num = null;
                }
            }
        }
        Integer num4 = vectorTextViewParams.f13998l;
        if (num4 == null) {
            Integer num5 = vectorTextViewParams.f14002p;
            if (num5 != null) {
                num4 = Integer.valueOf(textView.getContext().getResources().getDimensionPixelSize(num5.intValue()));
            } else {
                num4 = null;
            }
            if (num4 == null) {
                if (num2 != null) {
                    num4 = Integer.valueOf(textView.getContext().getResources().getDimensionPixelSize(num2.intValue()));
                } else {
                    num4 = null;
                }
            }
        }
        Drawable drawable5 = vectorTextViewParams.f13992e;
        if (drawable5 == null) {
            Integer num6 = vectorTextViewParams.f13988a;
            if (num6 != null) {
                drawable5 = j.a.a(textView.getContext(), num6.intValue());
            } else {
                drawable5 = null;
            }
        }
        Integer num7 = vectorTextViewParams.f14001o;
        if (drawable5 != null) {
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            drawable = g.M(drawable5, context, num4, num);
            g.Q(drawable, num7);
        } else {
            drawable = null;
        }
        Drawable drawable6 = vectorTextViewParams.f13993f;
        if (drawable6 == null) {
            Integer num8 = vectorTextViewParams.f13989b;
            if (num8 != null) {
                drawable6 = j.a.a(textView.getContext(), num8.intValue());
            } else {
                drawable6 = null;
            }
        }
        if (drawable6 != null) {
            Context context2 = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            drawable2 = g.M(drawable6, context2, num4, num);
            g.Q(drawable2, num7);
        } else {
            drawable2 = null;
        }
        Drawable drawable7 = vectorTextViewParams.f13994g;
        if (drawable7 == null) {
            Integer num9 = vectorTextViewParams.f13990c;
            if (num9 != null) {
                drawable7 = j.a.a(textView.getContext(), num9.intValue());
            } else {
                drawable7 = null;
            }
        }
        if (drawable7 != null) {
            Context context3 = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "context");
            drawable3 = g.M(drawable7, context3, num4, num);
            g.Q(drawable3, num7);
        } else {
            drawable3 = null;
        }
        Drawable drawable8 = vectorTextViewParams.h;
        if (drawable8 == null) {
            Integer num10 = vectorTextViewParams.f13991d;
            if (num10 != null) {
                drawable8 = j.a.a(textView.getContext(), num10.intValue());
            } else {
                drawable8 = null;
            }
        }
        if (drawable8 != null) {
            Context context4 = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "context");
            drawable4 = g.M(drawable8, context4, num4, num);
            g.Q(drawable4, num7);
        }
        if (vectorTextViewParams.f13995i) {
            textView.setCompoundDrawablesWithIntrinsicBounds(drawable2, drawable4, drawable, drawable3);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable4, drawable2, drawable3);
        }
        Integer num11 = vectorTextViewParams.f13997k;
        if (num11 != null) {
            textView.setCompoundDrawablePadding(num11.intValue());
        } else {
            Integer num12 = vectorTextViewParams.f14000n;
            if (num12 != null) {
                textView.setCompoundDrawablePadding(textView.getContext().getResources().getDimensionPixelSize(num12.intValue()));
            }
        }
        textView.setContentDescription(vectorTextViewParams.f13996j);
    }
}
