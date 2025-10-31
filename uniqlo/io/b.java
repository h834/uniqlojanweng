package io;

import aj.h;
import aj.n;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.r;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.skydoves.balloon.radius.RadiusLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import l0.g;
import lj.k;
import lj.l;
import org.jetbrains.annotations.NotNull;

/* compiled from: IqDescriptionToolTip.kt */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final r f17160a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final h f17161b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final aj.a f17162c;

    /* compiled from: IqDescriptionToolTip.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        public static b a(Context context, r lifecycleOwner) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            h.a aVar = new h.a(context);
            aVar.g();
            aVar.e();
            Context context2 = aVar.f1040a;
            Intrinsics.checkNotNullParameter(context2, "<this>");
            aVar.f1055q = j0.a.getColor(context2, R.color.white);
            aVar.c(n.FADE);
            aVar.d(15.0f);
            aVar.h = true;
            aVar.C = a0.a.c(1, r2);
            aVar.F = false;
            aVar.S = false;
            aVar.I = lifecycleOwner;
            aVar.E = Integer.valueOf(com.uniqlo.sg.catalogue.R.layout.view_iq_description_tooltip_floating);
            aj.a aVar2 = aj.a.END;
            aVar.a(aVar2);
            aVar.f1042c = a0.a.c(1, 0);
            aVar.f(240);
            aVar.f1049k = 0.5f;
            aVar.b(16);
            aVar.f1053o = os.b.a(TypedValue.applyDimension(1, 8, Resources.getSystem().getDisplayMetrics()));
            aVar.H = -1L;
            return new b(lifecycleOwner, new h(context2, aVar), aVar2);
        }
    }

    /* compiled from: IqDescriptionToolTip.kt */
    /* renamed from: io.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public /* synthetic */ class C0240b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f17163a;

        static {
            int[] iArr = new int[aj.a.values().length];
            try {
                iArr[aj.a.BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[aj.a.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f17163a = iArr;
        }
    }

    static {
        new a();
    }

    public b(r rVar, h hVar, aj.a aVar) {
        this.f17160a = rVar;
        this.f17161b = hVar;
        this.f17162c = aVar;
    }

    public static void a(final b bVar, FloatingActionButton anchor, String iqSpeechBubbleText, Function0 onTextClick, final Function0 onCloseClick) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(iqSpeechBubbleText, "iqSpeechBubbleText");
        Intrinsics.checkNotNullParameter(onTextClick, "onTextClick");
        Intrinsics.checkNotNullParameter(onCloseClick, "onCloseClick");
        RadiusLayout radiusLayout = bVar.f17161b.f1033c.f6831d;
        Intrinsics.checkNotNullExpressionValue(radiusLayout, "binding.balloonCard");
        ImageView imageView = (ImageView) radiusLayout.findViewById(com.uniqlo.sg.catalogue.R.id.close_button);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: io.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Function0 onCloseClick2 = Function0.this;
                    Intrinsics.checkNotNullParameter(onCloseClick2, "$onCloseClick");
                    b this$0 = bVar;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    onCloseClick2.invoke();
                    this$0.f17161b.j();
                }
            });
        }
        TextView textView = (TextView) radiusLayout.findViewById(com.uniqlo.sg.catalogue.R.id.text);
        if (textView != null) {
            textView.setText(iqSpeechBubbleText);
            textView.setOnClickListener(new l(1, onTextClick));
            int b9 = (int) (k.b(44) + k.b(16) + textView.getPaint().measureText(iqSpeechBubbleText));
            aj.a aVar = aj.a.BOTTOM;
            aj.a aVar2 = bVar.f17162c;
            if (aVar2 == aVar) {
                textView.setMinWidth(Math.min((int) (k.b(44) + k.b(16) + textView.getPaint().measureText(iqSpeechBubbleText)), (int) k.b(320)));
            }
            if (aVar2 == aj.a.END) {
                textView.setPadding((int) k.b(16), 0, (int) k.b(44), 0);
                textView.setWidth(b9);
            }
        }
        new Handler(Looper.getMainLooper()).postDelayed(new g(17, bVar, anchor), -1L);
    }
}
