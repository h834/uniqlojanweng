package dj;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ms.j;

/* compiled from: ViewProperty.kt */
/* loaded from: classes2.dex */
public final class c {

    /* compiled from: ViewProperty.kt */
    /* loaded from: classes2.dex */
    public static final class a extends j implements Function0<Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f11982a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(0);
            this.f11982a = view;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            this.f11982a.invalidate();
            return Unit.f21786a;
        }
    }

    public static final /* synthetic */ b a(View view, Object obj) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return new b(obj, new a(view));
    }
}
