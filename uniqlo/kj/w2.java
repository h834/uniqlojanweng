package kj;

import java.util.Calendar;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DataModule_ProvideCalenderFactory.java */
/* loaded from: classes2.dex */
public final class w2 implements lp.b<Calendar> {

    /* compiled from: DataModule_ProvideCalenderFactory.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final w2 f21366a = new w2();
    }

    @Override // wr.a
    public final Object get() {
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        ac.g.h(calendar);
        return calendar;
    }
}
