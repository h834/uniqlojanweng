package ek;

import com.fastretailing.data.navigation.entity.CmsContentVariantType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class c0 extends o {

    /* renamed from: a, reason: collision with root package name */
    public final List<o> f13030a;

    /* renamed from: b, reason: collision with root package name */
    public final CmsContentVariantType f13031b;

    /* renamed from: c, reason: collision with root package name */
    public final Boolean f13032c;

    public c0(List list, CmsContentVariantType cmsContentVariantType, Boolean bool, @NotNull r contentCardER) {
        Intrinsics.checkNotNullParameter(contentCardER, "contentCardER");
        this.f13030a = list;
        this.f13031b = cmsContentVariantType;
        this.f13032c = bool;
    }
}
