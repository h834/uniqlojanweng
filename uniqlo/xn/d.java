package xn;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.h0;
import androidx.fragment.app.q0;
import ao.m;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xn.b;

/* compiled from: MessageListPagerAdapter.kt */
/* loaded from: classes2.dex */
public final class d extends q0 {

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final Context f36296j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final List<f> f36297k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public d(@NotNull h0 fm2, @NotNull Context context, @NotNull List<? extends f> messageTabItems) {
        super(fm2, 1);
        Intrinsics.checkNotNullParameter(fm2, "fm");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messageTabItems, "messageTabItems");
        this.f36296j = context;
        this.f36297k = messageTabItems;
    }

    @Override // c5.a
    public final int c() {
        return this.f36297k.size();
    }

    @Override // c5.a
    @NotNull
    public final CharSequence e(int i10) {
        String string = this.f36296j.getString(this.f36297k.get(i10).getTitle());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // androidx.fragment.app.q0
    @NotNull
    public final Fragment m(int i10) {
        f fVar = this.f36297k.get(i10);
        int deliverySegment = fVar.getDeliverySegment();
        boolean z10 = true;
        if (deliverySegment != f.WhatsNew.getDeliverySegment() && deliverySegment != f.ForYou.getDeliverySegment()) {
            z10 = false;
        }
        if (z10) {
            b.a aVar = b.f36257q0;
            int deliverySegment2 = fVar.getDeliverySegment();
            aVar.getClass();
            b bVar = new b();
            Bundle bundle = new Bundle();
            bundle.putInt("delivery_segment", deliverySegment2);
            bVar.k0(bundle);
            return bVar;
        }
        int i11 = m.f6132n0;
        return new m();
    }
}
