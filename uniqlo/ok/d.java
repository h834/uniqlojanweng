package ok;

import com.uniqlo.sg.catalogue.R;
import h1.o;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wl.b0;

/* compiled from: FavoriteActionMenuViewModel.kt */
/* loaded from: classes2.dex */
public final class d extends rj.a {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final ok.a f25869p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final b0 f25870q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final hj.a f25871r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final hj.d f25872s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final ArrayList<j> f25873t;

    @NotNull
    public final tr.b<ArrayList<j>> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final o<Integer> f25874v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final o<Integer> f25875w;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: FavoriteActionMenuViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        private final int color;
        private final int message;
        public static final a ADD_SUCCESSFULLY = new a("ADD_SUCCESSFULLY", 0, R.string.text_added_wishlist, R.color.secondary_teal);
        public static final a HAS_BEEN_ADDED = new a("HAS_BEEN_ADDED", 1, R.string.text_item_already_added, R.color.tertiary_gray_500);
        public static final a DELETE_FAILED = new a("DELETE_FAILED", 2, R.string.text_error_failed_remove_wishlist, R.color.error_red);
        public static final a ALL_ITEM_DELETED = new a("ALL_ITEM_DELETED", 3, R.string.text_all_removed, R.color.tertiary_gray_500);
        public static final a EMPTY = new a("EMPTY", 4, R.string.wishlist_action_menu_empty_item, R.color.tertiary_gray_500);

        private static final /* synthetic */ a[] $values() {
            return new a[]{ADD_SUCCESSFULLY, HAS_BEEN_ADDED, DELETE_FAILED, ALL_ITEM_DELETED, EMPTY};
        }

        static {
            a[] $values = $values();
            $VALUES = $values;
            $ENTRIES = fs.b.a($values);
        }

        private a(String str, int i10, int i11, int i12) {
            this.message = i11;
            this.color = i12;
        }

        @NotNull
        public static fs.a<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        public final int getColor() {
            return this.color;
        }

        public final int getMessage() {
            return this.message;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull ok.a useCase, @NotNull b0 productUseCase, @NotNull hj.a analyticsManager, @NotNull hj.d certonaDataCollectionManager) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(productUseCase, "productUseCase");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(certonaDataCollectionManager, "certonaDataCollectionManager");
        this.f25869p = useCase;
        this.f25870q = productUseCase;
        this.f25871r = analyticsManager;
        this.f25872s = certonaDataCollectionManager;
        this.f25873t = new ArrayList<>();
        this.u = androidx.activity.b.l("create(...)");
        this.f25874v = new o<>(Integer.valueOf(R.string.wishlist_action_menu_empty_item));
        this.f25875w = new o<>(Integer.valueOf(R.color.secondary_teal));
    }

    public final void x(@NotNull a status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.f25874v.s(Integer.valueOf(status.getMessage()));
        this.f25875w.s(Integer.valueOf(status.getColor()));
    }
}
