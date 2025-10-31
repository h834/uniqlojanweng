package rk;

import com.uniqlo.ja.catalogue.view.mobile.home.c;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BottomNavigationViewModel.kt */
/* loaded from: classes2.dex */
public final class a extends ms.j implements Function1<zm.a, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f29731a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f29732b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d dVar, String str) {
        super(1);
        this.f29731a = dVar;
        this.f29732b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(zm.a aVar) {
        zm.a it = aVar;
        Intrinsics.checkNotNullParameter(it, "it");
        HashMap hashMap = new HashMap();
        hashMap.put(c.a.HOME, Boolean.valueOf(it.W));
        hashMap.put(c.a.NAVIGATION, Boolean.valueOf(it.X));
        hashMap.put(c.a.MEMBERSHIP, Boolean.valueOf(it.Y));
        hashMap.put(c.a.WISHLIST, Boolean.valueOf(it.Z));
        this.f29731a.E.c(new Pair<>(hashMap, this.f29732b));
        return Unit.f21786a;
    }
}
