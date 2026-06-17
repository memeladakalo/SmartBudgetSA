package com.example.smartbudgetsa.data;

/**
 * Data Access Object for Badge operations
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\bH\'J\u0014\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\bH\'J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u00a7@\u00a2\u0006\u0002\u0010\u0010\u00a8\u0006\u0011\u00c0\u0006\u0003"}, d2 = {"Lcom/example/smartbudgetsa/data/BadgeDao;", "", "insertBadge", "", "badge", "Lcom/example/smartbudgetsa/models/Badge;", "(Lcom/example/smartbudgetsa/models/Badge;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllBadges", "Lkotlinx/coroutines/flow/Flow;", "", "getUnlockedBadges", "updateBadge", "", "unlockBadge", "badgeName", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
@androidx.room.Dao()
public abstract interface BadgeDao {
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertBadge(@org.jetbrains.annotations.NotNull()
    com.example.smartbudgetsa.models.Badge badge, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM badges")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.example.smartbudgetsa.models.Badge>> getAllBadges();
    
    @androidx.room.Query(value = "SELECT * FROM badges WHERE isUnlocked = 1")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.example.smartbudgetsa.models.Badge>> getUnlockedBadges();
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateBadge(@org.jetbrains.annotations.NotNull()
    com.example.smartbudgetsa.models.Badge badge, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "UPDATE badges SET isUnlocked = 1 WHERE name = :badgeName")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object unlockBadge(@org.jetbrains.annotations.NotNull()
    java.lang.String badgeName, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}