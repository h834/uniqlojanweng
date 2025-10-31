package em;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CategoryBusinessModel.kt */
/* loaded from: classes2.dex */
public class a implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final int f13284a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f13285b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f13286c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final List<Integer> f13287d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final List<String> f13288e;

    public a(int i10, @NotNull String name, @NotNull String key, @NotNull List<Integer> parentIds, @NotNull List<String> parentKeys) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(parentIds, "parentIds");
        Intrinsics.checkNotNullParameter(parentKeys, "parentKeys");
        this.f13284a = i10;
        this.f13285b = name;
        this.f13286c = key;
        this.f13287d = parentIds;
        this.f13288e = parentKeys;
    }
}
