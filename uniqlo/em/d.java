package em;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.b0;

/* compiled from: CategoryBusinessModel.kt */
/* loaded from: classes2.dex */
public final class d extends a {

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f13289f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(int i10, @NotNull String name, @NotNull String genderKey, @NotNull b0 parentIds, @NotNull b0 parentKeys) {
        super(i10, name, genderKey, parentIds, parentKeys);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(genderKey, "genderKey");
        Intrinsics.checkNotNullParameter(parentIds, "parentIds");
        Intrinsics.checkNotNullParameter(parentKeys, "parentKeys");
        this.f13289f = genderKey;
    }
}
