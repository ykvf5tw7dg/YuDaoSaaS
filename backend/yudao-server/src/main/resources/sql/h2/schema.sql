-- H2 Database Schema (Converted from MySQL)
SET MODE MySQL;
SET REFERENTIAL_INTEGRITY FALSE;

create table if not exists ACT_EVT_LOG
(
 LOG_NR_ bigint auto_increment
 primary key,
 TYPE_ varchar(64) null,
 PROC_DEF_ID_ varchar(64) null,
 PROC_INST_ID_ varchar(64) null,
 EXECUTION_ID_ varchar(64) null,
 TASK_ID_ varchar(64) null,
 TIME_STAMP_ timestamp default CURRENT_TIMESTAMP not null,
 USER_ID_ varchar(255) null,
 DATA_ blob null,
 LOCK_OWNER_ varchar(255) null,
 LOCK_TIME_ timestamp null,
 IS_PROCESSED_ tinyint default 0 null
);

create table if not exists ACT_GE_PROPERTY
(
 NAME_ varchar(64) not null
 primary key,
 VALUE_ varchar(300) null,
 REV_ int null
);

create table if not exists ACT_HI_ACTINST
(
 ID_ varchar(64) not null
 primary key,
 REV_ int default 1 null,
 PROC_DEF_ID_ varchar(64) not null,
 PROC_INST_ID_ varchar(64) not null,
 EXECUTION_ID_ varchar(64) not null,
 ACT_ID_ varchar(255) not null,
 TASK_ID_ varchar(64) null,
 CALL_PROC_INST_ID_ varchar(64) null,
 ACT_NAME_ varchar(255) null,
 ACT_TYPE_ varchar(255) not null,
 ASSIGNEE_ varchar(255) null,
 START_TIME_ datetime not null,
 END_TIME_ datetime null,
 TRANSACTION_ORDER_ int null,
 DURATION_ bigint null,
 DELETE_REASON_ varchar(4000) null,
 TENANT_ID_ varchar(255) default '' null
);

create index if not exists ACT_IDX_HI_ACT_INST_END
 on ACT_HI_ACTINST (END_TIME_);

create index if not exists ACT_IDX_HI_ACT_INST_EXEC
 on ACT_HI_ACTINST (EXECUTION_ID_, ACT_ID_);

create index if not exists ACT_IDX_HI_ACT_INST_PROCINST
 on ACT_HI_ACTINST (PROC_INST_ID_, ACT_ID_);

create index if not exists ACT_IDX_HI_ACT_INST_START
 on ACT_HI_ACTINST (START_TIME_);

create table if not exists ACT_HI_ATTACHMENT
(
 ID_ varchar(64) not null
 primary key,
 REV_ int null,
 USER_ID_ varchar(255) null,
 NAME_ varchar(255) null,
 DESCRIPTION_ varchar(4000) null,
 TYPE_ varchar(255) null,
 TASK_ID_ varchar(64) null,
 PROC_INST_ID_ varchar(64) null,
 URL_ varchar(4000) null,
 CONTENT_ID_ varchar(64) null,
 TIME_ datetime null
);

create table if not exists ACT_HI_COMMENT
(
 ID_ varchar(64) not null
 primary key,
 TYPE_ varchar(255) null,
 TIME_ datetime not null,
 USER_ID_ varchar(255) null,
 TASK_ID_ varchar(64) null,
 PROC_INST_ID_ varchar(64) null,
 ACTION_ varchar(255) null,
 MESSAGE_ varchar(4000) null,
 FULL_MSG_ blob null
);

create table if not exists ACT_HI_DETAIL
(
 ID_ varchar(64) not null
 primary key,
 TYPE_ varchar(255) not null,
 PROC_INST_ID_ varchar(64) null,
 EXECUTION_ID_ varchar(64) null,
 TASK_ID_ varchar(64) null,
 ACT_INST_ID_ varchar(64) null,
 NAME_ varchar(255) not null,
 VAR_TYPE_ varchar(255) null,
 REV_ int null,
 TIME_ datetime not null,
 BYTEARRAY_ID_ varchar(64) null,
 DOUBLE_ double null,
 LONG_ bigint null,
 TEXT_ varchar(4000) null,
 TEXT2_ varchar(4000) null
);

create index if not exists ACT_IDX_HI_DETAIL_ACT_INST
 on ACT_HI_DETAIL (ACT_INST_ID_);

create index if not exists ACT_IDX_HI_DETAIL_NAME
 on ACT_HI_DETAIL (NAME_);

create index if not exists ACT_IDX_HI_DETAIL_PROC_INST
 on ACT_HI_DETAIL (PROC_INST_ID_);

create index if not exists ACT_IDX_HI_DETAIL_TASK_ID
 on ACT_HI_DETAIL (TASK_ID_);

create index if not exists ACT_IDX_HI_DETAIL_TIME
 on ACT_HI_DETAIL (TIME_);

create table if not exists ACT_HI_ENTITYLINK
(
 ID_ varchar(64) not null
 primary key,
 LINK_TYPE_ varchar(255) null,
 CREATE_TIME_ datetime null,
 SCOPE_ID_ varchar(255) null,
 SUB_SCOPE_ID_ varchar(255) null,
 SCOPE_TYPE_ varchar(255) null,
 SCOPE_DEFINITION_ID_ varchar(255) null,
 PARENT_ELEMENT_ID_ varchar(255) null,
 REF_SCOPE_ID_ varchar(255) null,
 REF_SCOPE_TYPE_ varchar(255) null,
 REF_SCOPE_DEFINITION_ID_ varchar(255) null,
 ROOT_SCOPE_ID_ varchar(255) null,
 ROOT_SCOPE_TYPE_ varchar(255) null,
 HIERARCHY_TYPE_ varchar(255) null
);

create index if not exists ACT_IDX_HI_ENT_LNK_REF_SCOPE
 on ACT_HI_ENTITYLINK (REF_SCOPE_ID_, REF_SCOPE_TYPE_, LINK_TYPE_);

create index if not exists ACT_IDX_HI_ENT_LNK_ROOT_SCOPE
 on ACT_HI_ENTITYLINK (ROOT_SCOPE_ID_, ROOT_SCOPE_TYPE_, LINK_TYPE_);

create index if not exists ACT_IDX_HI_ENT_LNK_SCOPE
 on ACT_HI_ENTITYLINK (SCOPE_ID_, SCOPE_TYPE_, LINK_TYPE_);

create index if not exists ACT_IDX_HI_ENT_LNK_SCOPE_DEF
 on ACT_HI_ENTITYLINK (SCOPE_DEFINITION_ID_, SCOPE_TYPE_, LINK_TYPE_);

create table if not exists ACT_HI_IDENTITYLINK
(
 ID_ varchar(64) not null
 primary key,
 GROUP_ID_ varchar(255) null,
 TYPE_ varchar(255) null,
 USER_ID_ varchar(255) null,
 TASK_ID_ varchar(64) null,
 CREATE_TIME_ datetime null,
 PROC_INST_ID_ varchar(64) null,
 SCOPE_ID_ varchar(255) null,
 SUB_SCOPE_ID_ varchar(255) null,
 SCOPE_TYPE_ varchar(255) null,
 SCOPE_DEFINITION_ID_ varchar(255) null
);

create index if not exists ACT_IDX_HI_IDENT_LNK_PROCINST
 on ACT_HI_IDENTITYLINK (PROC_INST_ID_);

create index if not exists ACT_IDX_HI_IDENT_LNK_SCOPE
 on ACT_HI_IDENTITYLINK (SCOPE_ID_, SCOPE_TYPE_);

create index if not exists ACT_IDX_HI_IDENT_LNK_SCOPE_DEF
 on ACT_HI_IDENTITYLINK (SCOPE_DEFINITION_ID_, SCOPE_TYPE_);

create index if not exists ACT_IDX_HI_IDENT_LNK_SUB_SCOPE
 on ACT_HI_IDENTITYLINK (SUB_SCOPE_ID_, SCOPE_TYPE_);

create index if not exists ACT_IDX_HI_IDENT_LNK_TASK
 on ACT_HI_IDENTITYLINK (TASK_ID_);

create index if not exists ACT_IDX_HI_IDENT_LNK_USER
 on ACT_HI_IDENTITYLINK (USER_ID_);

create table if not exists ACT_HI_PROCINST
(
 ID_ varchar(64) not null
 primary key,
 REV_ int default 1 null,
 PROC_INST_ID_ varchar(64) not null,
 BUSINESS_KEY_ varchar(255) null,
 PROC_DEF_ID_ varchar(64) not null,
 START_TIME_ datetime not null,
 END_TIME_ datetime null,
 DURATION_ bigint null,
 START_USER_ID_ varchar(255) null,
 START_ACT_ID_ varchar(255) null,
 END_ACT_ID_ varchar(255) null,
 SUPER_PROCESS_INSTANCE_ID_ varchar(64) null,
 DELETE_REASON_ varchar(4000) null,
 TENANT_ID_ varchar(255) default '' null,
 NAME_ varchar(255) null,
 CALLBACK_ID_ varchar(255) null,
 CALLBACK_TYPE_ varchar(255) null,
 REFERENCE_ID_ varchar(255) null,
 REFERENCE_TYPE_ varchar(255) null,
 PROPAGATED_STAGE_INST_ID_ varchar(255) null,
 BUSINESS_STATUS_ varchar(255) null,
 constraint PROC_INST_ID_
 unique (PROC_INST_ID_)
);

create index if not exists ACT_IDX_HI_PRO_INST_END
 on ACT_HI_PROCINST (END_TIME_);

create index if not exists ACT_IDX_HI_PRO_I_BUSKEY
 on ACT_HI_PROCINST (BUSINESS_KEY_);

create index if not exists ACT_IDX_HI_PRO_SUPER_PROCINST
 on ACT_HI_PROCINST (SUPER_PROCESS_INSTANCE_ID_);

create table if not exists ACT_HI_TASKINST
(
 ID_ varchar(64) not null
 primary key,
 REV_ int default 1 null,
 PROC_DEF_ID_ varchar(64) null,
 TASK_DEF_ID_ varchar(64) null,
 TASK_DEF_KEY_ varchar(255) null,
 PROC_INST_ID_ varchar(64) null,
 EXECUTION_ID_ varchar(64) null,
 SCOPE_ID_ varchar(255) null,
 SUB_SCOPE_ID_ varchar(255) null,
 SCOPE_TYPE_ varchar(255) null,
 SCOPE_DEFINITION_ID_ varchar(255) null,
 PROPAGATED_STAGE_INST_ID_ varchar(255) null,
 NAME_ varchar(255) null,
 PARENT_TASK_ID_ varchar(64) null,
 DESCRIPTION_ varchar(4000) null,
 OWNER_ varchar(255) null,
 ASSIGNEE_ varchar(255) null,
 START_TIME_ datetime not null,
 CLAIM_TIME_ datetime null,
 END_TIME_ datetime null,
 DURATION_ bigint null,
 DELETE_REASON_ varchar(4000) null,
 PRIORITY_ int null,
 DUE_DATE_ datetime null,
 FORM_KEY_ varchar(255) null,
 CATEGORY_ varchar(255) null,
 TENANT_ID_ varchar(255) default '' null,
 LAST_UPDATED_TIME_ datetime null
);

create index if not exists ACT_IDX_HI_TASK_INST_PROCINST
 on ACT_HI_TASKINST (PROC_INST_ID_);

create index if not exists ACT_IDX_HI_TASK_SCOPE
 on ACT_HI_TASKINST (SCOPE_ID_, SCOPE_TYPE_);

create index if not exists ACT_IDX_HI_TASK_SCOPE_DEF
 on ACT_HI_TASKINST (SCOPE_DEFINITION_ID_, SCOPE_TYPE_);

create index if not exists ACT_IDX_HI_TASK_SUB_SCOPE
 on ACT_HI_TASKINST (SUB_SCOPE_ID_, SCOPE_TYPE_);

create table if not exists ACT_HI_TSK_LOG
(
 ID_ bigint auto_increment
 primary key,
 TYPE_ varchar(64) null,
 TASK_ID_ varchar(64) not null,
 TIME_STAMP_ timestamp default CURRENT_TIMESTAMP not null,
 USER_ID_ varchar(255) null,
 DATA_ varchar(4000) null,
 EXECUTION_ID_ varchar(64) null,
 PROC_INST_ID_ varchar(64) null,
 PROC_DEF_ID_ varchar(64) null,
 SCOPE_ID_ varchar(255) null,
 SCOPE_DEFINITION_ID_ varchar(255) null,
 SUB_SCOPE_ID_ varchar(255) null,
 SCOPE_TYPE_ varchar(255) null,
 TENANT_ID_ varchar(255) default '' null
);

create table if not exists ACT_HI_VARINST
(
 ID_ varchar(64) not null
 primary key,
 REV_ int default 1 null,
 PROC_INST_ID_ varchar(64) null,
 EXECUTION_ID_ varchar(64) null,
 TASK_ID_ varchar(64) null,
 NAME_ varchar(255) not null,
 VAR_TYPE_ varchar(100) null,
 SCOPE_ID_ varchar(255) null,
 SUB_SCOPE_ID_ varchar(255) null,
 SCOPE_TYPE_ varchar(255) null,
 BYTEARRAY_ID_ varchar(64) null,
 DOUBLE_ double null,
 LONG_ bigint null,
 TEXT_ varchar(4000) null,
 TEXT2_ varchar(4000) null,
 CREATE_TIME_ datetime null,
 LAST_UPDATED_TIME_ datetime null
);

create index if not exists ACT_IDX_HI_PROCVAR_EXE
 on ACT_HI_VARINST (EXECUTION_ID_);

create index if not exists ACT_IDX_HI_PROCVAR_NAME_TYPE
 on ACT_HI_VARINST (NAME_, VAR_TYPE_);

create index if not exists ACT_IDX_HI_PROCVAR_PROC_INST
 on ACT_HI_VARINST (PROC_INST_ID_);

create index if not exists ACT_IDX_HI_PROCVAR_TASK_ID
 on ACT_HI_VARINST (TASK_ID_);

create index if not exists ACT_IDX_HI_VAR_SCOPE_ID_TYPE
 on ACT_HI_VARINST (SCOPE_ID_, SCOPE_TYPE_);

create index if not exists ACT_IDX_HI_VAR_SUB_ID_TYPE
 on ACT_HI_VARINST (SUB_SCOPE_ID_, SCOPE_TYPE_);

create table if not exists ACT_ID_BYTEARRAY
(
 ID_ varchar(64) not null
 primary key,
 REV_ int null,
 NAME_ varchar(255) null,
 BYTES_ blob null
);

create table if not exists ACT_ID_GROUP
(
 ID_ varchar(64) not null
 primary key,
 REV_ int null,
 NAME_ varchar(255) null,
 TYPE_ varchar(255) null
);

create table if not exists ACT_ID_INFO
(
 ID_ varchar(64) not null
 primary key,
 REV_ int null,
 USER_ID_ varchar(64) null,
 TYPE_ varchar(64) null,
 KEY_ varchar(255) null,
 VALUE_ varchar(255) null,
 PASSWORD_ blob null,
 PARENT_ID_ varchar(255) null
);

create table if not exists ACT_ID_PRIV
(
 ID_ varchar(64) not null
 primary key,
 NAME_ varchar(255) not null,
 constraint ACT_UNIQ_PRIV_NAME
 unique (NAME_)
);

create table if not exists ACT_ID_PRIV_MAPPING
(
 ID_ varchar(64) not null
 primary key,
 PRIV_ID_ varchar(64) not null,
 USER_ID_ varchar(255) null,
 GROUP_ID_ varchar(255) null,
 constraint ACT_FK_PRIV_MAPPING
 foreign key (PRIV_ID_) references ACT_ID_PRIV (ID_)
);

create index if not exists ACT_IDX_PRIV_GROUP
 on ACT_ID_PRIV_MAPPING (GROUP_ID_);

create index if not exists ACT_IDX_PRIV_USER
 on ACT_ID_PRIV_MAPPING (USER_ID_);

create table if not exists ACT_ID_PROPERTY
(
 NAME_ varchar(64) not null
 primary key,
 VALUE_ varchar(300) null,
 REV_ int null
);

create table if not exists ACT_ID_TOKEN
(
 ID_ varchar(64) not null
 primary key,
 REV_ int null,
 TOKEN_VALUE_ varchar(255) null,
 TOKEN_DATE_ timestamp default CURRENT_TIMESTAMP not null,
 IP_ADDRESS_ varchar(255) null,
 USER_AGENT_ varchar(255) null,
 USER_ID_ varchar(255) null,
 TOKEN_DATA_ varchar(2000) null
);

create table if not exists ACT_ID_USER
(
 ID_ varchar(64) not null
 primary key,
 REV_ int null,
 FIRST_ varchar(255) null,
 LAST_ varchar(255) null,
 DISPLAY_NAME_ varchar(255) null,
 EMAIL_ varchar(255) null,
 PWD_ varchar(255) null,
 PICTURE_ID_ varchar(64) null,
 TENANT_ID_ varchar(255) default '' null
);

create table if not exists ACT_ID_MEMBERSHIP
(
 USER_ID_ varchar(64) not null,
 GROUP_ID_ varchar(64) not null,
 primary key (USER_ID_, GROUP_ID_),
 constraint ACT_FK_MEMB_GROUP
 foreign key (GROUP_ID_) references ACT_ID_GROUP (ID_),
 constraint ACT_FK_MEMB_USER
 foreign key (USER_ID_) references ACT_ID_USER (ID_)
);

create table if not exists ACT_RE_DEPLOYMENT
(
 ID_ varchar(64) not null
 primary key,
 NAME_ varchar(255) null,
 CATEGORY_ varchar(255) null,
 KEY_ varchar(255) null,
 TENANT_ID_ varchar(255) default '' null,
 DEPLOY_TIME_ timestamp null,
 DERIVED_FROM_ varchar(64) null,
 DERIVED_FROM_ROOT_ varchar(64) null,
 PARENT_DEPLOYMENT_ID_ varchar(255) null,
 ENGINE_VERSION_ varchar(255) null
);

create table if not exists ACT_GE_BYTEARRAY
(
 ID_ varchar(64) not null
 primary key,
 REV_ int null,
 NAME_ varchar(255) null,
 DEPLOYMENT_ID_ varchar(64) null,
 BYTES_ blob null,
 GENERATED_ tinyint null,
 constraint ACT_FK_BYTEARR_DEPL
 foreign key (DEPLOYMENT_ID_) references ACT_RE_DEPLOYMENT (ID_)
);

create table if not exists ACT_RE_MODEL
(
 ID_ varchar(64) not null
 primary key,
 REV_ int null,
 NAME_ varchar(255) null,
 KEY_ varchar(255) null,
 CATEGORY_ varchar(255) null,
 CREATE_TIME_ timestamp null,
 LAST_UPDATE_TIME_ timestamp null,
 VERSION_ int null,
 META_INFO_ varchar(4000) null,
 DEPLOYMENT_ID_ varchar(64) null,
 EDITOR_SOURCE_VALUE_ID_ varchar(64) null,
 EDITOR_SOURCE_EXTRA_VALUE_ID_ varchar(64) null,
 TENANT_ID_ varchar(255) default '' null,
 constraint ACT_FK_MODEL_DEPLOYMENT
 foreign key (DEPLOYMENT_ID_) references ACT_RE_DEPLOYMENT (ID_),
 constraint ACT_FK_MODEL_SOURCE
 foreign key (EDITOR_SOURCE_VALUE_ID_) references ACT_GE_BYTEARRAY (ID_),
 constraint ACT_FK_MODEL_SOURCE_EXTRA
 foreign key (EDITOR_SOURCE_EXTRA_VALUE_ID_) references ACT_GE_BYTEARRAY (ID_)
);

create table if not exists ACT_RE_PROCDEF
(
 ID_ varchar(64) not null
 primary key,
 REV_ int null,
 CATEGORY_ varchar(255) null,
 NAME_ varchar(255) null,
 KEY_ varchar(255) not null,
 VERSION_ int not null,
 DEPLOYMENT_ID_ varchar(64) null,
 RESOURCE_NAME_ varchar(4000) null,
 DGRM_RESOURCE_NAME_ varchar(4000) null,
 DESCRIPTION_ varchar(4000) null,
 HAS_START_FORM_KEY_ tinyint null,
 HAS_GRAPHICAL_NOTATION_ tinyint null,
 SUSPENSION_STATE_ int null,
 TENANT_ID_ varchar(255) default '' null,
 ENGINE_VERSION_ varchar(255) null,
 DERIVED_FROM_ varchar(64) null,
 DERIVED_FROM_ROOT_ varchar(64) null,
 DERIVED_VERSION_ int default 0 not null,
 constraint ACT_UNIQ_PROCDEF
 unique (KEY_, VERSION_, DERIVED_VERSION_, TENANT_ID_)
);

create table if not exists ACT_PROCDEF_INFO
(
 ID_ varchar(64) not null
 primary key,
 PROC_DEF_ID_ varchar(64) not null,
 REV_ int null,
 INFO_JSON_ID_ varchar(64) null,
 constraint ACT_UNIQ_INFO_PROCDEF
 unique (PROC_DEF_ID_),
 constraint ACT_FK_INFO_JSON_BA
 foreign key (INFO_JSON_ID_) references ACT_GE_BYTEARRAY (ID_),
 constraint ACT_FK_INFO_PROCDEF
 foreign key (PROC_DEF_ID_) references ACT_RE_PROCDEF (ID_)
);

create index if not exists ACT_IDX_INFO_PROCDEF
 on ACT_PROCDEF_INFO (PROC_DEF_ID_);

create table if not exists ACT_RU_ACTINST
(
 ID_ varchar(64) not null
 primary key,
 REV_ int default 1 null,
 PROC_DEF_ID_ varchar(64) not null,
 PROC_INST_ID_ varchar(64) not null,
 EXECUTION_ID_ varchar(64) not null,
 ACT_ID_ varchar(255) not null,
 TASK_ID_ varchar(64) null,
 CALL_PROC_INST_ID_ varchar(64) null,
 ACT_NAME_ varchar(255) null,
 ACT_TYPE_ varchar(255) not null,
 ASSIGNEE_ varchar(255) null,
 START_TIME_ datetime not null,
 END_TIME_ datetime null,
 DURATION_ bigint null,
 TRANSACTION_ORDER_ int null,
 DELETE_REASON_ varchar(4000) null,
 TENANT_ID_ varchar(255) default '' null
);

create index if not exists ACT_IDX_RU_ACTI_END
 on ACT_RU_ACTINST (END_TIME_);

create index if not exists ACT_IDX_RU_ACTI_EXEC
 on ACT_RU_ACTINST (EXECUTION_ID_);

create index if not exists ACT_IDX_RU_ACTI_EXEC_ACT
 on ACT_RU_ACTINST (EXECUTION_ID_, ACT_ID_);

create index if not exists ACT_IDX_RU_ACTI_PROC
 on ACT_RU_ACTINST (PROC_INST_ID_);

create index if not exists ACT_IDX_RU_ACTI_PROC_ACT
 on ACT_RU_ACTINST (PROC_INST_ID_, ACT_ID_);

create index if not exists ACT_IDX_RU_ACTI_START
 on ACT_RU_ACTINST (START_TIME_);

create index if not exists ACT_IDX_RU_ACTI_TASK
 on ACT_RU_ACTINST (TASK_ID_);

create table if not exists ACT_RU_ENTITYLINK
(
 ID_ varchar(64) not null
 primary key,
 REV_ int null,
 CREATE_TIME_ datetime null,
 LINK_TYPE_ varchar(255) null,
 SCOPE_ID_ varchar(255) null,
 SUB_SCOPE_ID_ varchar(255) null,
 SCOPE_TYPE_ varchar(255) null,
 SCOPE_DEFINITION_ID_ varchar(255) null,
 PARENT_ELEMENT_ID_ varchar(255) null,
 REF_SCOPE_ID_ varchar(255) null,
 REF_SCOPE_TYPE_ varchar(255) null,
 REF_SCOPE_DEFINITION_ID_ varchar(255) null,
 ROOT_SCOPE_ID_ varchar(255) null,
 ROOT_SCOPE_TYPE_ varchar(255) null,
 HIERARCHY_TYPE_ varchar(255) null
);

create index if not exists ACT_IDX_ENT_LNK_REF_SCOPE
 on ACT_RU_ENTITYLINK (REF_SCOPE_ID_, REF_SCOPE_TYPE_, LINK_TYPE_);

create index if not exists ACT_IDX_ENT_LNK_ROOT_SCOPE
 on ACT_RU_ENTITYLINK (ROOT_SCOPE_ID_, ROOT_SCOPE_TYPE_, LINK_TYPE_);

create index if not exists ACT_IDX_ENT_LNK_SCOPE
 on ACT_RU_ENTITYLINK (SCOPE_ID_, SCOPE_TYPE_, LINK_TYPE_);

create index if not exists ACT_IDX_ENT_LNK_SCOPE_DEF
 on ACT_RU_ENTITYLINK (SCOPE_DEFINITION_ID_, SCOPE_TYPE_, LINK_TYPE_);

create table if not exists ACT_RU_EXECUTION
(
 ID_ varchar(64) not null
 primary key,
 REV_ int null,
 PROC_INST_ID_ varchar(64) null,
 BUSINESS_KEY_ varchar(255) null,
 PARENT_ID_ varchar(64) null,
 PROC_DEF_ID_ varchar(64) null,
 SUPER_EXEC_ varchar(64) null,
 ROOT_PROC_INST_ID_ varchar(64) null,
 ACT_ID_ varchar(255) null,
 IS_ACTIVE_ tinyint null,
 IS_CONCURRENT_ tinyint null,
 IS_SCOPE_ tinyint null,
 IS_EVENT_SCOPE_ tinyint null,
 IS_MI_ROOT_ tinyint null,
 SUSPENSION_STATE_ int null,
 CACHED_ENT_STATE_ int null,
 TENANT_ID_ varchar(255) default '' null,
 NAME_ varchar(255) null,
 START_ACT_ID_ varchar(255) null,
 START_TIME_ datetime null,
 START_USER_ID_ varchar(255) null,
 LOCK_TIME_ timestamp null,
 LOCK_OWNER_ varchar(255) null,
 IS_COUNT_ENABLED_ tinyint null,
 EVT_SUBSCR_COUNT_ int null,
 TASK_COUNT_ int null,
 JOB_COUNT_ int null,
 TIMER_JOB_COUNT_ int null,
 SUSP_JOB_COUNT_ int null,
 DEADLETTER_JOB_COUNT_ int null,
 EXTERNAL_WORKER_JOB_COUNT_ int null,
 VAR_COUNT_ int null,
 ID_LINK_COUNT_ int null,
 CALLBACK_ID_ varchar(255) null,
 CALLBACK_TYPE_ varchar(255) null,
 REFERENCE_ID_ varchar(255) null,
 REFERENCE_TYPE_ varchar(255) null,
 PROPAGATED_STAGE_INST_ID_ varchar(255) null,
 BUSINESS_STATUS_ varchar(255) null,
 constraint ACT_FK_EXE_PARENT
 foreign key (PARENT_ID_) references ACT_RU_EXECUTION (ID_)
 on delete cascade,
 constraint ACT_FK_EXE_PROCDEF
 foreign key (PROC_DEF_ID_) references ACT_RE_PROCDEF (ID_),
 constraint ACT_FK_EXE_PROCINST
 foreign key (PROC_INST_ID_) references ACT_RU_EXECUTION (ID_)
 on update cascade on delete cascade,
 constraint ACT_FK_EXE_SUPER
 foreign key (SUPER_EXEC_) references ACT_RU_EXECUTION (ID_)
 on delete cascade
);

create table if not exists ACT_RU_DEADLETTER_JOB
(
 ID_ varchar(64) not null
 primary key,
 REV_ int null,
 CATEGORY_ varchar(255) null,
 TYPE_ varchar(255) not null,
 EXCLUSIVE_ tinyint(1) null,
 EXECUTION_ID_ varchar(64) null,
 PROCESS_INSTANCE_ID_ varchar(64) null,
 PROC_DEF_ID_ varchar(64) null,
 ELEMENT_ID_ varchar(255) null,
 ELEMENT_NAME_ varchar(255) null,
 SCOPE_ID_ varchar(255) null,
 SUB_SCOPE_ID_ varchar(255) null,
 SCOPE_TYPE_ varchar(255) null,
 SCOPE_DEFINITION_ID_ varchar(255) null,
 CORRELATION_ID_ varchar(255) null,
 EXCEPTION_STACK_ID_ varchar(64) null,
 EXCEPTION_MSG_ varchar(4000) null,
 DUEDATE_ timestamp null,
 REPEAT_ varchar(255) null,
 HANDLER_TYPE_ varchar(255) null,
 HANDLER_CFG_ varchar(4000) null,
 CUSTOM_VALUES_ID_ varchar(64) null,
 CREATE_TIME_ timestamp null,
 TENANT_ID_ varchar(255) default '' null,
 constraint ACT_FK_DEADLETTER_JOB_CUSTOM_VALUES
 foreign key (CUSTOM_VALUES_ID_) references ACT_GE_BYTEARRAY (ID_),
 constraint ACT_FK_DEADLETTER_JOB_EXCEPTION
 foreign key (EXCEPTION_STACK_ID_) references ACT_GE_BYTEARRAY (ID_),
 constraint ACT_FK_DEADLETTER_JOB_EXECUTION
 foreign key (EXECUTION_ID_) references ACT_RU_EXECUTION (ID_),
 constraint ACT_FK_DEADLETTER_JOB_PROCESS_INSTANCE
 foreign key (PROCESS_INSTANCE_ID_) references ACT_RU_EXECUTION (ID_),
 constraint ACT_FK_DEADLETTER_JOB_PROC_DEF
 foreign key (PROC_DEF_ID_) references ACT_RE_PROCDEF (ID_)
);

create index if not exists ACT_IDX_DEADLETTER_JOB_CORRELATION_ID
 on ACT_RU_DEADLETTER_JOB (CORRELATION_ID_);

create index if not exists ACT_IDX_DEADLETTER_JOB_CUSTOM_VALUES_ID
 on ACT_RU_DEADLETTER_JOB (CUSTOM_VALUES_ID_);

create index if not exists ACT_IDX_DEADLETTER_JOB_EXCEPTION_STACK_ID
 on ACT_RU_DEADLETTER_JOB (EXCEPTION_STACK_ID_);

create index if not exists ACT_IDX_DJOB_SCOPE
 on ACT_RU_DEADLETTER_JOB (SCOPE_ID_, SCOPE_TYPE_);

create index if not exists ACT_IDX_DJOB_SCOPE_DEF
 on ACT_RU_DEADLETTER_JOB (SCOPE_DEFINITION_ID_, SCOPE_TYPE_);

create index if not exists ACT_IDX_DJOB_SUB_SCOPE
 on ACT_RU_DEADLETTER_JOB (SUB_SCOPE_ID_, SCOPE_TYPE_);

create table if not exists ACT_RU_EVENT_SUBSCR
(
 ID_ varchar(64) not null
 primary key,
 REV_ int null,
 EVENT_TYPE_ varchar(255) not null,
 EVENT_NAME_ varchar(255) null,
 EXECUTION_ID_ varchar(64) null,
 PROC_INST_ID_ varchar(64) null,
 ACTIVITY_ID_ varchar(64) null,
 CONFIGURATION_ varchar(255) null,
 CREATED_ timestamp default CURRENT_TIMESTAMP not null,
 PROC_DEF_ID_ varchar(64) null,
 SUB_SCOPE_ID_ varchar(64) null,
 SCOPE_ID_ varchar(64) null,
 SCOPE_DEFINITION_ID_ varchar(64) null,
 SCOPE_TYPE_ varchar(64) null,
 LOCK_TIME_ timestamp null,
 LOCK_OWNER_ varchar(255) null,
 TENANT_ID_ varchar(255) default '' null,
 constraint ACT_FK_EVENT_EXEC
 foreign key (EXECUTION_ID_) references ACT_RU_EXECUTION (ID_)
);

create index if not exists ACT_IDX_EVENT_SUBSCR_CONFIG_
 on ACT_RU_EVENT_SUBSCR (CONFIGURATION_);

create index if not exists ACT_IDX_EVENT_SUBSCR_SCOPEREF_
 on ACT_RU_EVENT_SUBSCR (SCOPE_ID_, SCOPE_TYPE_);

create index if not exists ACT_IDC_EXEC_ROOT
 on ACT_RU_EXECUTION (ROOT_PROC_INST_ID_);

create index if not exists ACT_IDX_EXEC_BUSKEY
 on ACT_RU_EXECUTION (BUSINESS_KEY_);

create index if not exists ACT_IDX_EXEC_REF_ID_
 on ACT_RU_EXECUTION (REFERENCE_ID_);

create table if not exists ACT_RU_EXTERNAL_JOB
(
 ID_ varchar(64) not null
 primary key,
 REV_ int null,
 CATEGORY_ varchar(255) null,
 TYPE_ varchar(255) not null,
 LOCK_EXP_TIME_ timestamp null,
 LOCK_OWNER_ varchar(255) null,
 EXCLUSIVE_ tinyint(1) null,
 EXECUTION_ID_ varchar(64) null,
 PROCESS_INSTANCE_ID_ varchar(64) null,
 PROC_DEF_ID_ varchar(64) null,
 ELEMENT_ID_ varchar(255) null,
 ELEMENT_NAME_ varchar(255) null,
 SCOPE_ID_ varchar(255) null,
 SUB_SCOPE_ID_ varchar(255) null,
 SCOPE_TYPE_ varchar(255) null,
 SCOPE_DEFINITION_ID_ varchar(255) null,
 CORRELATION_ID_ varchar(255) null,
 RETRIES_ int null,
 EXCEPTION_STACK_ID_ varchar(64) null,
 EXCEPTION_MSG_ varchar(4000) null,
 DUEDATE_ timestamp null,
 REPEAT_ varchar(255) null,
 HANDLER_TYPE_ varchar(255) null,
 HANDLER_CFG_ varchar(4000) null,
 CUSTOM_VALUES_ID_ varchar(64) null,
 CREATE_TIME_ timestamp null,
 TENANT_ID_ varchar(255) default '' null,
 constraint ACT_FK_EXTERNAL_JOB_CUSTOM_VALUES
 foreign key (CUSTOM_VALUES_ID_) references ACT_GE_BYTEARRAY (ID_),
 constraint ACT_FK_EXTERNAL_JOB_EXCEPTION
 foreign key (EXCEPTION_STACK_ID_) references ACT_GE_BYTEARRAY (ID_)
);

create index if not exists ACT_IDX_EJOB_SCOPE
 on ACT_RU_EXTERNAL_JOB (SCOPE_ID_, SCOPE_TYPE_);

create index if not exists ACT_IDX_EJOB_SCOPE_DEF
 on ACT_RU_EXTERNAL_JOB (SCOPE_DEFINITION_ID_, SCOPE_TYPE_);

create index if not exists ACT_IDX_EJOB_SUB_SCOPE
 on ACT_RU_EXTERNAL_JOB (SUB_SCOPE_ID_, SCOPE_TYPE_);

create index if not exists ACT_IDX_EXTERNAL_JOB_CORRELATION_ID
 on ACT_RU_EXTERNAL_JOB (CORRELATION_ID_);

create index if not exists ACT_IDX_EXTERNAL_JOB_CUSTOM_VALUES_ID
 on ACT_RU_EXTERNAL_JOB (CUSTOM_VALUES_ID_);

create index if not exists ACT_IDX_EXTERNAL_JOB_EXCEPTION_STACK_ID
 on ACT_RU_EXTERNAL_JOB (EXCEPTION_STACK_ID_);

create table if not exists ACT_RU_HISTORY_JOB
(
 ID_ varchar(64) not null
 primary key,
 REV_ int null,
 LOCK_EXP_TIME_ timestamp null,
 LOCK_OWNER_ varchar(255) null,
 RETRIES_ int null,
 EXCEPTION_STACK_ID_ varchar(64) null,
 EXCEPTION_MSG_ varchar(4000) null,
 HANDLER_TYPE_ varchar(255) null,
 HANDLER_CFG_ varchar(4000) null,
 CUSTOM_VALUES_ID_ varchar(64) null,
 ADV_HANDLER_CFG_ID_ varchar(64) null,
 CREATE_TIME_ timestamp null,
 SCOPE_TYPE_ varchar(255) null,
 TENANT_ID_ varchar(255) default '' null
);

create table if not exists ACT_RU_JOB
(
 ID_ varchar(64) not null
 primary key,
 REV_ int null,
 CATEGORY_ varchar(255) null,
 TYPE_ varchar(255) not null,
 LOCK_EXP_TIME_ timestamp null,
 LOCK_OWNER_ varchar(255) null,
 EXCLUSIVE_ tinyint(1) null,
 EXECUTION_ID_ varchar(64) null,
 PROCESS_INSTANCE_ID_ varchar(64) null,
 PROC_DEF_ID_ varchar(64) null,
 ELEMENT_ID_ varchar(255) null,
 ELEMENT_NAME_ varchar(255) null,
 SCOPE_ID_ varchar(255) null,
 SUB_SCOPE_ID_ varchar(255) null,
 SCOPE_TYPE_ varchar(255) null,
 SCOPE_DEFINITION_ID_ varchar(255) null,
 CORRELATION_ID_ varchar(255) null,
 RETRIES_ int null,
 EXCEPTION_STACK_ID_ varchar(64) null,
 EXCEPTION_MSG_ varchar(4000) null,
 DUEDATE_ timestamp null,
 REPEAT_ varchar(255) null,
 HANDLER_TYPE_ varchar(255) null,
 HANDLER_CFG_ varchar(4000) null,
 CUSTOM_VALUES_ID_ varchar(64) null,
 CREATE_TIME_ timestamp null,
 TENANT_ID_ varchar(255) default '' null,
 constraint ACT_FK_JOB_CUSTOM_VALUES
 foreign key (CUSTOM_VALUES_ID_) references ACT_GE_BYTEARRAY (ID_),
 constraint ACT_FK_JOB_EXCEPTION
 foreign key (EXCEPTION_STACK_ID_) references ACT_GE_BYTEARRAY (ID_),
 constraint ACT_FK_JOB_EXECUTION
 foreign key (EXECUTION_ID_) references ACT_RU_EXECUTION (ID_),
 constraint ACT_FK_JOB_PROCESS_INSTANCE
 foreign key (PROCESS_INSTANCE_ID_) references ACT_RU_EXECUTION (ID_),
 constraint ACT_FK_JOB_PROC_DEF
 foreign key (PROC_DEF_ID_) references ACT_RE_PROCDEF (ID_)
);

create index if not exists ACT_IDX_JOB_CORRELATION_ID
 on ACT_RU_JOB (CORRELATION_ID_);

create index if not exists ACT_IDX_JOB_CUSTOM_VALUES_ID
 on ACT_RU_JOB (CUSTOM_VALUES_ID_);

create index if not exists ACT_IDX_JOB_EXCEPTION_STACK_ID
 on ACT_RU_JOB (EXCEPTION_STACK_ID_);

create index if not exists ACT_IDX_JOB_SCOPE
 on ACT_RU_JOB (SCOPE_ID_, SCOPE_TYPE_);

create index if not exists ACT_IDX_JOB_SCOPE_DEF
 on ACT_RU_JOB (SCOPE_DEFINITION_ID_, SCOPE_TYPE_);

create index if not exists ACT_IDX_JOB_SUB_SCOPE
 on ACT_RU_JOB (SUB_SCOPE_ID_, SCOPE_TYPE_);

create table if not exists ACT_RU_SUSPENDED_JOB
(
 ID_ varchar(64) not null
 primary key,
 REV_ int null,
 CATEGORY_ varchar(255) null,
 TYPE_ varchar(255) not null,
 EXCLUSIVE_ tinyint(1) null,
 EXECUTION_ID_ varchar(64) null,
 PROCESS_INSTANCE_ID_ varchar(64) null,
 PROC_DEF_ID_ varchar(64) null,
 ELEMENT_ID_ varchar(255) null,
 ELEMENT_NAME_ varchar(255) null,
 SCOPE_ID_ varchar(255) null,
 SUB_SCOPE_ID_ varchar(255) null,
 SCOPE_TYPE_ varchar(255) null,
 SCOPE_DEFINITION_ID_ varchar(255) null,
 CORRELATION_ID_ varchar(255) null,
 RETRIES_ int null,
 EXCEPTION_STACK_ID_ varchar(64) null,
 EXCEPTION_MSG_ varchar(4000) null,
 DUEDATE_ timestamp null,
 REPEAT_ varchar(255) null,
 HANDLER_TYPE_ varchar(255) null,
 HANDLER_CFG_ varchar(4000) null,
 CUSTOM_VALUES_ID_ varchar(64) null,
 CREATE_TIME_ timestamp null,
 TENANT_ID_ varchar(255) default '' null,
 constraint ACT_FK_SUSPENDED_JOB_CUSTOM_VALUES
 foreign key (CUSTOM_VALUES_ID_) references ACT_GE_BYTEARRAY (ID_),
 constraint ACT_FK_SUSPENDED_JOB_EXCEPTION
 foreign key (EXCEPTION_STACK_ID_) references ACT_GE_BYTEARRAY (ID_),
 constraint ACT_FK_SUSPENDED_JOB_EXECUTION
 foreign key (EXECUTION_ID_) references ACT_RU_EXECUTION (ID_),
 constraint ACT_FK_SUSPENDED_JOB_PROCESS_INSTANCE
 foreign key (PROCESS_INSTANCE_ID_) references ACT_RU_EXECUTION (ID_),
 constraint ACT_FK_SUSPENDED_JOB_PROC_DEF
 foreign key (PROC_DEF_ID_) references ACT_RE_PROCDEF (ID_)
);

create index if not exists ACT_IDX_SJOB_SCOPE
 on ACT_RU_SUSPENDED_JOB (SCOPE_ID_, SCOPE_TYPE_);

create index if not exists ACT_IDX_SJOB_SCOPE_DEF
 on ACT_RU_SUSPENDED_JOB (SCOPE_DEFINITION_ID_, SCOPE_TYPE_);

create index if not exists ACT_IDX_SJOB_SUB_SCOPE
 on ACT_RU_SUSPENDED_JOB (SUB_SCOPE_ID_, SCOPE_TYPE_);

create index if not exists ACT_IDX_SUSPENDED_JOB_CORRELATION_ID
 on ACT_RU_SUSPENDED_JOB (CORRELATION_ID_);

create index if not exists ACT_IDX_SUSPENDED_JOB_CUSTOM_VALUES_ID
 on ACT_RU_SUSPENDED_JOB (CUSTOM_VALUES_ID_);

create index if not exists ACT_IDX_SUSPENDED_JOB_EXCEPTION_STACK_ID
 on ACT_RU_SUSPENDED_JOB (EXCEPTION_STACK_ID_);

create table if not exists ACT_RU_TASK
(
 ID_ varchar(64) not null
 primary key,
 REV_ int null,
 EXECUTION_ID_ varchar(64) null,
 PROC_INST_ID_ varchar(64) null,
 PROC_DEF_ID_ varchar(64) null,
 TASK_DEF_ID_ varchar(64) null,
 SCOPE_ID_ varchar(255) null,
 SUB_SCOPE_ID_ varchar(255) null,
 SCOPE_TYPE_ varchar(255) null,
 SCOPE_DEFINITION_ID_ varchar(255) null,
 PROPAGATED_STAGE_INST_ID_ varchar(255) null,
 NAME_ varchar(255) null,
 PARENT_TASK_ID_ varchar(64) null,
 DESCRIPTION_ varchar(4000) null,
 TASK_DEF_KEY_ varchar(255) null,
 OWNER_ varchar(255) null,
 ASSIGNEE_ varchar(255) null,
 DELEGATION_ varchar(64) null,
 PRIORITY_ int null,
 CREATE_TIME_ timestamp null,
 DUE_DATE_ datetime null,
 CATEGORY_ varchar(255) null,
 SUSPENSION_STATE_ int null,
 TENANT_ID_ varchar(255) default '' null,
 FORM_KEY_ varchar(255) null,
 CLAIM_TIME_ datetime null,
 IS_COUNT_ENABLED_ tinyint null,
 VAR_COUNT_ int null,
 ID_LINK_COUNT_ int null,
 SUB_TASK_COUNT_ int null,
 constraint ACT_FK_TASK_EXE
 foreign key (EXECUTION_ID_) references ACT_RU_EXECUTION (ID_),
 constraint ACT_FK_TASK_PROCDEF
 foreign key (PROC_DEF_ID_) references ACT_RE_PROCDEF (ID_),
 constraint ACT_FK_TASK_PROCINST
 foreign key (PROC_INST_ID_) references ACT_RU_EXECUTION (ID_)
);

create table if not exists ACT_RU_IDENTITYLINK
(
 ID_ varchar(64) not null
 primary key,
 REV_ int null,
 GROUP_ID_ varchar(255) null,
 TYPE_ varchar(255) null,
 USER_ID_ varchar(255) null,
 TASK_ID_ varchar(64) null,
 PROC_INST_ID_ varchar(64) null,
 PROC_DEF_ID_ varchar(64) null,
 SCOPE_ID_ varchar(255) null,
 SUB_SCOPE_ID_ varchar(255) null,
 SCOPE_TYPE_ varchar(255) null,
 SCOPE_DEFINITION_ID_ varchar(255) null,
 constraint ACT_FK_ATHRZ_PROCEDEF
 foreign key (PROC_DEF_ID_) references ACT_RE_PROCDEF (ID_),
 constraint ACT_FK_IDL_PROCINST
 foreign key (PROC_INST_ID_) references ACT_RU_EXECUTION (ID_),
 constraint ACT_FK_TSKASS_TASK
 foreign key (TASK_ID_) references ACT_RU_TASK (ID_)
);

create index if not exists ACT_IDX_ATHRZ_PROCEDEF
 on ACT_RU_IDENTITYLINK (PROC_DEF_ID_);

create index if not exists ACT_IDX_IDENT_LNK_GROUP
 on ACT_RU_IDENTITYLINK (GROUP_ID_);

create index if not exists ACT_IDX_IDENT_LNK_SCOPE
 on ACT_RU_IDENTITYLINK (SCOPE_ID_, SCOPE_TYPE_);

create index if not exists ACT_IDX_IDENT_LNK_SCOPE_DEF
 on ACT_RU_IDENTITYLINK (SCOPE_DEFINITION_ID_, SCOPE_TYPE_);

create index if not exists ACT_IDX_IDENT_LNK_SUB_SCOPE
 on ACT_RU_IDENTITYLINK (SUB_SCOPE_ID_, SCOPE_TYPE_);

create index if not exists ACT_IDX_IDENT_LNK_USER
 on ACT_RU_IDENTITYLINK (USER_ID_);

create index if not exists ACT_IDX_TASK_CREATE
 on ACT_RU_TASK (CREATE_TIME_);

create index if not exists ACT_IDX_TASK_SCOPE
 on ACT_RU_TASK (SCOPE_ID_, SCOPE_TYPE_);

create index if not exists ACT_IDX_TASK_SCOPE_DEF
 on ACT_RU_TASK (SCOPE_DEFINITION_ID_, SCOPE_TYPE_);

create index if not exists ACT_IDX_TASK_SUB_SCOPE
 on ACT_RU_TASK (SUB_SCOPE_ID_, SCOPE_TYPE_);

create table if not exists ACT_RU_TIMER_JOB
(
 ID_ varchar(64) not null
 primary key,
 REV_ int null,
 CATEGORY_ varchar(255) null,
 TYPE_ varchar(255) not null,
 LOCK_EXP_TIME_ timestamp null,
 LOCK_OWNER_ varchar(255) null,
 EXCLUSIVE_ tinyint(1) null,
 EXECUTION_ID_ varchar(64) null,
 PROCESS_INSTANCE_ID_ varchar(64) null,
 PROC_DEF_ID_ varchar(64) null,
 ELEMENT_ID_ varchar(255) null,
 ELEMENT_NAME_ varchar(255) null,
 SCOPE_ID_ varchar(255) null,
 SUB_SCOPE_ID_ varchar(255) null,
 SCOPE_TYPE_ varchar(255) null,
 SCOPE_DEFINITION_ID_ varchar(255) null,
 CORRELATION_ID_ varchar(255) null,
 RETRIES_ int null,
 EXCEPTION_STACK_ID_ varchar(64) null,
 EXCEPTION_MSG_ varchar(4000) null,
 DUEDATE_ timestamp null,
 REPEAT_ varchar(255) null,
 HANDLER_TYPE_ varchar(255) null,
 HANDLER_CFG_ varchar(4000) null,
 CUSTOM_VALUES_ID_ varchar(64) null,
 CREATE_TIME_ timestamp null,
 TENANT_ID_ varchar(255) default '' null,
 constraint ACT_FK_TIMER_JOB_CUSTOM_VALUES
 foreign key (CUSTOM_VALUES_ID_) references ACT_GE_BYTEARRAY (ID_),
 constraint ACT_FK_TIMER_JOB_EXCEPTION
 foreign key (EXCEPTION_STACK_ID_) references ACT_GE_BYTEARRAY (ID_),
 constraint ACT_FK_TIMER_JOB_EXECUTION
 foreign key (EXECUTION_ID_) references ACT_RU_EXECUTION (ID_),
 constraint ACT_FK_TIMER_JOB_PROCESS_INSTANCE
 foreign key (PROCESS_INSTANCE_ID_) references ACT_RU_EXECUTION (ID_),
 constraint ACT_FK_TIMER_JOB_PROC_DEF
 foreign key (PROC_DEF_ID_) references ACT_RE_PROCDEF (ID_)
);

create index if not exists ACT_IDX_TIMER_JOB_CORRELATION_ID
 on ACT_RU_TIMER_JOB (CORRELATION_ID_);

create index if not exists ACT_IDX_TIMER_JOB_CUSTOM_VALUES_ID
 on ACT_RU_TIMER_JOB (CUSTOM_VALUES_ID_);

create index if not exists ACT_IDX_TIMER_JOB_DUEDATE
 on ACT_RU_TIMER_JOB (DUEDATE_);

create index if not exists ACT_IDX_TIMER_JOB_EXCEPTION_STACK_ID
 on ACT_RU_TIMER_JOB (EXCEPTION_STACK_ID_);

create index if not exists ACT_IDX_TJOB_SCOPE
 on ACT_RU_TIMER_JOB (SCOPE_ID_, SCOPE_TYPE_);

create index if not exists ACT_IDX_TJOB_SCOPE_DEF
 on ACT_RU_TIMER_JOB (SCOPE_DEFINITION_ID_, SCOPE_TYPE_);

create index if not exists ACT_IDX_TJOB_SUB_SCOPE
 on ACT_RU_TIMER_JOB (SUB_SCOPE_ID_, SCOPE_TYPE_);

create table if not exists ACT_RU_VARIABLE
(
 ID_ varchar(64) not null
 primary key,
 REV_ int null,
 TYPE_ varchar(255) not null,
 NAME_ varchar(255) not null,
 EXECUTION_ID_ varchar(64) null,
 PROC_INST_ID_ varchar(64) null,
 TASK_ID_ varchar(64) null,
 SCOPE_ID_ varchar(255) null,
 SUB_SCOPE_ID_ varchar(255) null,
 SCOPE_TYPE_ varchar(255) null,
 BYTEARRAY_ID_ varchar(64) null,
 DOUBLE_ double null,
 LONG_ bigint null,
 TEXT_ varchar(4000) null,
 TEXT2_ varchar(4000) null,
 constraint ACT_FK_VAR_BYTEARRAY
 foreign key (BYTEARRAY_ID_) references ACT_GE_BYTEARRAY (ID_),
 constraint ACT_FK_VAR_EXE
 foreign key (EXECUTION_ID_) references ACT_RU_EXECUTION (ID_),
 constraint ACT_FK_VAR_PROCINST
 foreign key (PROC_INST_ID_) references ACT_RU_EXECUTION (ID_)
);

create index if not exists ACT_IDX_RU_VAR_SCOPE_ID_TYPE
 on ACT_RU_VARIABLE (SCOPE_ID_, SCOPE_TYPE_);

create index if not exists ACT_IDX_RU_VAR_SUB_ID_TYPE
 on ACT_RU_VARIABLE (SUB_SCOPE_ID_, SCOPE_TYPE_);

create index if not exists ACT_IDX_VARIABLE_TASK_ID
 on ACT_RU_VARIABLE (TASK_ID_);

create table if not exists FLW_CHANNEL_DEFINITION
(
 ID_ varchar(255) not null
 primary key,
 NAME_ varchar(255) null,
 VERSION_ int null,
 KEY_ varchar(255) null,
 CATEGORY_ varchar(255) null,
 DEPLOYMENT_ID_ varchar(255) null,
 CREATE_TIME_ datetime null,
 TENANT_ID_ varchar(255) null,
 RESOURCE_NAME_ varchar(255) null,
 DESCRIPTION_ varchar(255) null,
 TYPE_ varchar(255) null,
 IMPLEMENTATION_ varchar(255) null,
 constraint ACT_IDX_CHANNEL_DEF_UNIQ
 unique (KEY_, VERSION_, TENANT_ID_)
);

create table if not exists FLW_EVENT_DEFINITION
(
 ID_ varchar(255) not null
 primary key,
 NAME_ varchar(255) null,
 VERSION_ int null,
 KEY_ varchar(255) null,
 CATEGORY_ varchar(255) null,
 DEPLOYMENT_ID_ varchar(255) null,
 TENANT_ID_ varchar(255) null,
 RESOURCE_NAME_ varchar(255) null,
 DESCRIPTION_ varchar(255) null,
 constraint ACT_IDX_EVENT_DEF_UNIQ
 unique (KEY_, VERSION_, TENANT_ID_)
);

create table if not exists FLW_EVENT_DEPLOYMENT
(
 ID_ varchar(255) not null
 primary key,
 NAME_ varchar(255) null,
 CATEGORY_ varchar(255) null,
 DEPLOY_TIME_ datetime null,
 TENANT_ID_ varchar(255) null,
 PARENT_DEPLOYMENT_ID_ varchar(255) null
);

create table if not exists FLW_EVENT_RESOURCE
(
 ID_ varchar(255) not null
 primary key,
 NAME_ varchar(255) null,
 DEPLOYMENT_ID_ varchar(255) null,
 RESOURCE_BYTES_ blob null
);

create table if not exists FLW_EV_DATABASECHANGELOG
(
 ID varchar(255) not null,
 AUTHOR varchar(255) not null,
 FILENAME varchar(255) not null,
 DATEEXECUTED datetime not null,
 ORDEREXECUTED int not null,
 EXECTYPE varchar(10) not null,
 MD5SUM varchar(35) null,
 DESCRIPTION varchar(255) null,
 COMMENTS varchar(255) null,
 TAG varchar(255) null,
 LIQUIBASE varchar(20) null,
 CONTEXTS varchar(255) null,
 LABELS varchar(255) null,
 DEPLOYMENT_ID varchar(10) null
);

create table if not exists FLW_EV_DATABASECHANGELOGLOCK
(
 ID int not null
 primary key,
 LOCKED bit not null,
 LOCKGRANTED datetime null,
 LOCKEDBY varchar(255) null
);

create table if not exists FLW_RU_BATCH
(
 ID_ varchar(64) not null
 primary key,
 REV_ int null,
 TYPE_ varchar(64) not null,
 SEARCH_KEY_ varchar(255) null,
 SEARCH_KEY2_ varchar(255) null,
 CREATE_TIME_ datetime not null,
 COMPLETE_TIME_ datetime null,
 STATUS_ varchar(255) null,
 BATCH_DOC_ID_ varchar(64) null,
 TENANT_ID_ varchar(255) default '' null
);

create table if not exists FLW_RU_BATCH_PART
(
 ID_ varchar(64) not null
 primary key,
 REV_ int null,
 BATCH_ID_ varchar(64) null,
 TYPE_ varchar(64) not null,
 SCOPE_ID_ varchar(64) null,
 SUB_SCOPE_ID_ varchar(64) null,
 SCOPE_TYPE_ varchar(64) null,
 SEARCH_KEY_ varchar(255) null,
 SEARCH_KEY2_ varchar(255) null,
 CREATE_TIME_ datetime not null,
 COMPLETE_TIME_ datetime null,
 STATUS_ varchar(255) null,
 RESULT_DOC_ID_ varchar(64) null,
 TENANT_ID_ varchar(255) default '' null,
 constraint FLW_FK_BATCH_PART_PARENT
 foreign key (BATCH_ID_) references FLW_RU_BATCH (ID_)
);

create index if not exists FLW_IDX_BATCH_PART
 on FLW_RU_BATCH_PART (BATCH_ID_);

create table if not exists QRTZ_CALENDARS
(
 SCHED_NAME varchar(120) not null,
 CALENDAR_NAME varchar(190) not null,
 CALENDAR blob not null,
 primary key (SCHED_NAME, CALENDAR_NAME)
);

create table if not exists QRTZ_FIRED_TRIGGERS
(
 SCHED_NAME varchar(120) not null,
 ENTRY_ID varchar(95) not null,
 TRIGGER_NAME varchar(190) not null,
 TRIGGER_GROUP varchar(190) not null,
 INSTANCE_NAME varchar(190) not null,
 FIRED_TIME bigint not null,
 SCHED_TIME bigint not null,
 PRIORITY int not null,
 STATE varchar(16) not null,
 JOB_NAME varchar(190) null,
 JOB_GROUP varchar(190) null,
 IS_NONCONCURRENT varchar(1) null,
 REQUESTS_RECOVERY varchar(1) null,
 primary key (SCHED_NAME, ENTRY_ID)
);

create index if not exists IDX_QRTZ_FT_INST_JOB_REQ_RCVRY
 on QRTZ_FIRED_TRIGGERS (SCHED_NAME, INSTANCE_NAME, REQUESTS_RECOVERY);

create index if not exists IDX_QRTZ_FT_JG
 on QRTZ_FIRED_TRIGGERS (SCHED_NAME, JOB_GROUP);

create index if not exists IDX_QRTZ_FT_J_G
 on QRTZ_FIRED_TRIGGERS (SCHED_NAME, JOB_NAME, JOB_GROUP);

create index if not exists IDX_QRTZ_FT_TG
 on QRTZ_FIRED_TRIGGERS (SCHED_NAME, TRIGGER_GROUP);

create index if not exists IDX_QRTZ_FT_TRIG_INST_NAME
 on QRTZ_FIRED_TRIGGERS (SCHED_NAME, INSTANCE_NAME);

create index if not exists IDX_QRTZ_FT_T_G
 on QRTZ_FIRED_TRIGGERS (SCHED_NAME, TRIGGER_NAME, TRIGGER_GROUP);

create table if not exists QRTZ_JOB_DETAILS
(
 SCHED_NAME varchar(120) not null,
 JOB_NAME varchar(190) not null,
 JOB_GROUP varchar(190) not null,
 DESCRIPTION varchar(250) null,
 JOB_CLASS_NAME varchar(250) not null,
 IS_DURABLE varchar(1) not null,
 IS_NONCONCURRENT varchar(1) not null,
 IS_UPDATE_DATA varchar(1) not null,
 REQUESTS_RECOVERY varchar(1) not null,
 JOB_DATA blob null,
 primary key (SCHED_NAME, JOB_NAME, JOB_GROUP)
);

create index if not exists IDX_QRTZ_J_GRP
 on QRTZ_JOB_DETAILS (SCHED_NAME, JOB_GROUP);

create index if not exists IDX_QRTZ_J_REQ_RECOVERY
 on QRTZ_JOB_DETAILS (SCHED_NAME, REQUESTS_RECOVERY);

create table if not exists QRTZ_LOCKS
(
 SCHED_NAME varchar(120) not null,
 LOCK_NAME varchar(40) not null,
 primary key (SCHED_NAME, LOCK_NAME)
);

create table if not exists QRTZ_PAUSED_TRIGGER_GRPS
(
 SCHED_NAME varchar(120) not null,
 TRIGGER_GROUP varchar(190) not null,
 primary key (SCHED_NAME, TRIGGER_GROUP)
);

create table if not exists QRTZ_SCHEDULER_STATE
(
 SCHED_NAME varchar(120) not null,
 INSTANCE_NAME varchar(190) not null,
 LAST_CHECKIN_TIME bigint not null,
 CHECKIN_INTERVAL bigint not null,
 primary key (SCHED_NAME, INSTANCE_NAME)
);

create table if not exists QRTZ_TRIGGERS
(
 SCHED_NAME varchar(120) not null,
 TRIGGER_NAME varchar(190) not null,
 TRIGGER_GROUP varchar(190) not null,
 JOB_NAME varchar(190) not null,
 JOB_GROUP varchar(190) not null,
 DESCRIPTION varchar(250) null,
 NEXT_FIRE_TIME bigint null,
 PREV_FIRE_TIME bigint null,
 PRIORITY int null,
 TRIGGER_STATE varchar(16) not null,
 TRIGGER_TYPE varchar(8) not null,
 START_TIME bigint not null,
 END_TIME bigint null,
 CALENDAR_NAME varchar(190) null,
 MISFIRE_INSTR smallint null,
 JOB_DATA blob null,
 primary key (SCHED_NAME, TRIGGER_NAME, TRIGGER_GROUP),
 constraint qrtz_triggers_ibfk_1
 foreign key (SCHED_NAME, JOB_NAME, JOB_GROUP) references QRTZ_JOB_DETAILS (SCHED_NAME, JOB_NAME, JOB_GROUP)
);

create table if not exists QRTZ_BLOB_TRIGGERS
(
 SCHED_NAME varchar(120) not null,
 TRIGGER_NAME varchar(190) not null,
 TRIGGER_GROUP varchar(190) not null,
 BLOB_DATA blob null,
 primary key (SCHED_NAME, TRIGGER_NAME, TRIGGER_GROUP),
 constraint qrtz_blob_triggers_ibfk_1
 foreign key (SCHED_NAME, TRIGGER_NAME, TRIGGER_GROUP) references QRTZ_TRIGGERS (SCHED_NAME, TRIGGER_NAME, TRIGGER_GROUP)
);

create index if not exists SCHED_NAME
 on QRTZ_BLOB_TRIGGERS (SCHED_NAME, TRIGGER_NAME, TRIGGER_GROUP);

create table if not exists QRTZ_CRON_TRIGGERS
(
 SCHED_NAME varchar(120) not null,
 TRIGGER_NAME varchar(190) not null,
 TRIGGER_GROUP varchar(190) not null,
 CRON_EXPRESSION varchar(120) not null,
 TIME_ZONE_ID varchar(80) null,
 primary key (SCHED_NAME, TRIGGER_NAME, TRIGGER_GROUP),
 constraint qrtz_cron_triggers_ibfk_1
 foreign key (SCHED_NAME, TRIGGER_NAME, TRIGGER_GROUP) references QRTZ_TRIGGERS (SCHED_NAME, TRIGGER_NAME, TRIGGER_GROUP)
);

create table if not exists QRTZ_SIMPLE_TRIGGERS
(
 SCHED_NAME varchar(120) not null,
 TRIGGER_NAME varchar(190) not null,
 TRIGGER_GROUP varchar(190) not null,
 REPEAT_COUNT bigint not null,
 REPEAT_INTERVAL bigint not null,
 TIMES_TRIGGERED bigint not null,
 primary key (SCHED_NAME, TRIGGER_NAME, TRIGGER_GROUP),
 constraint qrtz_simple_triggers_ibfk_1
 foreign key (SCHED_NAME, TRIGGER_NAME, TRIGGER_GROUP) references QRTZ_TRIGGERS (SCHED_NAME, TRIGGER_NAME, TRIGGER_GROUP)
);

create table if not exists QRTZ_SIMPROP_TRIGGERS
(
 SCHED_NAME varchar(120) not null,
 TRIGGER_NAME varchar(190) not null,
 TRIGGER_GROUP varchar(190) not null,
 STR_PROP_1 varchar(512) null,
 STR_PROP_2 varchar(512) null,
 STR_PROP_3 varchar(512) null,
 INT_PROP_1 int null,
 INT_PROP_2 int null,
 LONG_PROP_1 bigint null,
 LONG_PROP_2 bigint null,
 DEC_PROP_1 decimal(13, 4) null,
 DEC_PROP_2 decimal(13, 4) null,
 BOOL_PROP_1 varchar(1) null,
 BOOL_PROP_2 varchar(1) null,
 primary key (SCHED_NAME, TRIGGER_NAME, TRIGGER_GROUP),
 constraint qrtz_simprop_triggers_ibfk_1
 foreign key (SCHED_NAME, TRIGGER_NAME, TRIGGER_GROUP) references QRTZ_TRIGGERS (SCHED_NAME, TRIGGER_NAME, TRIGGER_GROUP)
);

create index if not exists IDX_QRTZ_T_C
 on QRTZ_TRIGGERS (SCHED_NAME, CALENDAR_NAME);

create index if not exists IDX_QRTZ_T_G
 on QRTZ_TRIGGERS (SCHED_NAME, TRIGGER_GROUP);

create index if not exists IDX_QRTZ_T_J
 on QRTZ_TRIGGERS (SCHED_NAME, JOB_NAME, JOB_GROUP);

create index if not exists IDX_QRTZ_T_JG
 on QRTZ_TRIGGERS (SCHED_NAME, JOB_GROUP);

create index if not exists IDX_QRTZ_T_NEXT_FIRE_TIME
 on QRTZ_TRIGGERS (SCHED_NAME, NEXT_FIRE_TIME);

create index if not exists IDX_QRTZ_T_NFT_MISFIRE
 on QRTZ_TRIGGERS (SCHED_NAME, MISFIRE_INSTR, NEXT_FIRE_TIME);

create index if not exists IDX_QRTZ_T_NFT_ST
 on QRTZ_TRIGGERS (SCHED_NAME, TRIGGER_STATE, NEXT_FIRE_TIME);

create index if not exists IDX_QRTZ_T_NFT_ST_MISFIRE
 on QRTZ_TRIGGERS (SCHED_NAME, MISFIRE_INSTR, NEXT_FIRE_TIME, TRIGGER_STATE);

create index if not exists IDX_QRTZ_T_NFT_ST_MISFIRE_GRP
 on QRTZ_TRIGGERS (SCHED_NAME, MISFIRE_INSTR, NEXT_FIRE_TIME, TRIGGER_GROUP, TRIGGER_STATE);

create index if not exists IDX_QRTZ_T_N_G_STATE
 on QRTZ_TRIGGERS (SCHED_NAME, TRIGGER_GROUP, TRIGGER_STATE);

create index if not exists IDX_QRTZ_T_N_STATE
 on QRTZ_TRIGGERS (SCHED_NAME, TRIGGER_NAME, TRIGGER_GROUP, TRIGGER_STATE);

create index if not exists IDX_QRTZ_T_STATE
 on QRTZ_TRIGGERS (SCHED_NAME, TRIGGER_STATE);

create table if not exists infra_api_access_log
(
 id bigint auto_increment
 primary key,
 trace_id varchar(64) default '' not null,
 user_id bigint default 0 not null,
 user_type tinyint default 0 not null,
 application_name varchar(50) not null,
 request_method varchar(16) default '' not null,
 request_url varchar(255) default '' not null,
 request_params text null,
 response_body text null,
 user_ip varchar(50) not null,
 user_agent varchar(512) not null,
 operate_module varchar(50) null,
 operate_name varchar(50) null,
 operate_type tinyint default 0 null,
 begin_time datetime not null,
 end_time datetime not null,
 duration int not null,
 result_code int default 0 not null,
 result_msg varchar(512) default '' null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create index if not exists idx_create_time
 on infra_api_access_log (create_time);

create table if not exists infra_api_error_log
(
 id int auto_increment
 primary key,
 trace_id varchar(64) not null,
 user_id int default 0 not null,
 user_type tinyint default 0 not null,
 application_name varchar(50) not null,
 request_method varchar(16) not null,
 request_url varchar(255) not null,
 request_params varchar(8000) not null,
 user_ip varchar(50) not null,
 user_agent varchar(512) not null,
 exception_time datetime not null,
 exception_name varchar(128) default '' not null,
 exception_message text not null,
 exception_root_cause_message text not null,
 exception_stack_trace text not null,
 exception_class_name varchar(512) not null,
 exception_file_name varchar(512) not null,
 exception_method_name varchar(512) not null,
 exception_line_number int not null,
 process_status tinyint not null,
 process_time datetime null,
 process_user_id int default 0 null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create table if not exists infra_codegen_column
(
 id bigint auto_increment
 primary key,
 table_id bigint not null,
 column_name varchar(200) not null,
 data_type varchar(100) not null,
 column_comment varchar(500) not null,
 nullable bit not null,
 primary_key bit not null,
 ordinal_position int not null,
 java_type varchar(32) not null,
 java_field varchar(64) not null,
 dict_type varchar(200) default '' null,
 example varchar(64) null,
 create_operation bit not null,
 update_operation bit not null,
 list_operation bit not null,
 list_operation_condition varchar(32) default '=' not null,
 list_operation_result bit not null,
 html_type varchar(32) not null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null
);

create table if not exists infra_codegen_table
(
 id bigint auto_increment
 primary key,
 data_source_config_id bigint not null,
 scene tinyint default 1 not null,
 table_name varchar(200) default '' not null,
 table_comment varchar(500) default '' not null,
 remark varchar(500) null,
 module_name varchar(30) not null,
 business_name varchar(30) not null,
 class_name varchar(100) default '' not null,
 class_comment varchar(50) not null,
 author varchar(50) not null,
 template_type tinyint default 1 not null,
 front_type tinyint not null,
 parent_menu_id bigint null,
 master_table_id bigint null,
 sub_join_column_id bigint null,
 sub_join_many bit null,
 tree_parent_column_id bigint null,
 tree_name_column_id bigint null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null
);

create table if not exists infra_config
(
 id int auto_increment
 primary key,
 category varchar(50) not null,
 type tinyint not null,
 name varchar(100) default '' not null,
 config_key varchar(100) default '' not null,
 "value" varchar(500) default '' not null,
 visible bit not null,
 remark varchar(500) null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null
);

create table if not exists infra_data_source_config
(
 id bigint auto_increment
 primary key,
 name varchar(100) default '' not null,
 url varchar(1024) not null,
 username varchar(255) not null,
 password varchar(255) default '' not null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null
);

create table if not exists infra_file
(
 id bigint auto_increment
 primary key,
 config_id bigint null,
 name varchar(256) null,
 path varchar(512) not null,
 url varchar(1024) not null,
 type varchar(128) null,
 size int not null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null
);

create table if not exists infra_file_config
(
 id bigint auto_increment
 primary key,
 name varchar(63) not null,
 storage tinyint not null,
 remark varchar(255) null,
 master bit not null,
 config varchar(4096) not null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null
);

create table if not exists infra_file_content
(
 id bigint auto_increment
 primary key,
 config_id bigint not null,
 path varchar(512) not null,
 content mediumblob not null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null
);

create table if not exists infra_job
(
 id bigint auto_increment
 primary key,
 name varchar(32) not null,
 status tinyint not null,
 handler_name varchar(64) not null,
 handler_param varchar(255) null,
 cron_expression varchar(32) not null,
 retry_count int default 0 not null,
 retry_interval int default 0 not null,
 monitor_timeout int default 0 not null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null
);

create table if not exists infra_job_log
(
 id bigint auto_increment
 primary key,
 job_id bigint not null,
 handler_name varchar(64) not null,
 handler_param varchar(255) null,
 execute_index tinyint default 1 not null,
 begin_time datetime not null,
 end_time datetime null,
 duration int null,
 status tinyint not null,
 result varchar(4000) default '' null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null
);

create table if not exists knowledge_base
(
 id int auto_increment
 primary key,
 question varchar(500) not null,
 answer text not null,
 category varchar(100) null,
 last_sync_at datetime null,
 sync_status varchar(20) default 'pending' null,
 created_at datetime default CURRENT_TIMESTAMP not null,
 updated_at datetime default CURRENT_TIMESTAMP not null
);

create index if not exists idx_category
 on knowledge_base (category);

create index if not exists idx_sync_status
 on knowledge_base (sync_status);

create index if not exists idx_updated_at
 on knowledge_base (updated_at);

create table if not exists labor_attendance
(
 id bigint auto_increment
 primary key,
 employee_id varchar(16) not null,
 id_card_number varchar(18) not null,
 username varchar(50) not null,
 dispatch_company varchar(100) null,
 entry_date date null,
 attendance_period varchar(20) not null,
 standard_hours decimal(10, 2) default 0.00 null,
 overtime_hours decimal(10, 2) default 0.00 null,
 absence_hours decimal(10, 2) default 0.00 null,
 annual_leave_standard decimal(10, 2) default 0.00 null,
 used_leave_days decimal(10, 2) default 0.00 null,
 remaining_leave_days decimal(10, 2) default 0.00 null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 null
);

create index if not exists idx_attendance_period
 on labor_attendance (attendance_period);

create index if not exists idx_id_card_number
 on labor_attendance (id_card_number);

create table if not exists labor_client_company
(
 id bigint auto_increment
 primary key,
 name varchar(100) not null,
 leader varchar(50) null,
 phone varchar(20) null,
 email varchar(100) null,
 address varchar(200) null,
 remark varchar(500) null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 null,
 employee_count int default 0 null
);

create table if not exists labor_employee
(
 id bigint auto_increment
 primary key,
 employee_id varchar(16) not null,
 username varchar(50) null,
 dispatch_company varchar(100) null,
 client_company_id bigint not null,
 dispatch_position varchar(100) null,
 id_number varchar(18) null,
 hire_date date null,
 dispatch_months int null,
 probation_months int null,
 education_background varchar(50) null,
 major varchar(100) null,
 year_of_graduation varchar(10) null,
 previous_employer varchar(100) null,
 mobile varchar(20) null,
 emergency_contact varchar(50) null,
 bank_card_number varchar(20) null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 null
);

create index if not exists idx_id_number
 on labor_employee (id_number);

create index if not exists idx_mobile
 on labor_employee (mobile);

create table if not exists labor_insurance
(
 id bigint auto_increment
 primary key,
 employee_id bigint not null,
 company varchar(100) null,
 name varchar(50) null,
 id_number varchar(18) null,
 entry_date date null,
 pension_base decimal(10, 2) null,
 other_insurance_base decimal(10, 2) null,
 housing_fund_base decimal(10, 2) null,
 housing_fund decimal(10, 2) null,
 pension_insurance decimal(10, 2) null,
 medical_insurance decimal(10, 2) null,
 unemployment_insurance decimal(10, 2) null,
 total_insurance_deduction decimal(10, 2) null,
 current_month_tax decimal(10, 2) null,
 company_pension decimal(10, 2) null,
 local_pension_supplement decimal(10, 2) null,
 company_medical decimal(10, 2) null,
 company_unemployment decimal(10, 2) null,
 work_injury_insurance decimal(10, 2) null,
 maternity_insurance decimal(10, 2) null,
 company_housing_fund decimal(10, 2) null,
 total_company_contribution decimal(10, 2) null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 null
);

create index if not exists idx_employee_id
 on labor_insurance (employee_id);

create index if not exists idx_id_number
 on labor_insurance (id_number);

create table if not exists labor_mail_config
(
 id int auto_increment
 primary key,
 server varchar(255) not null,
 port int default 587 null,
 username varchar(255) not null,
 password varchar(255) not null,
 from_address varchar(255) not null,
 ssl_enabled tinyint(1) default 0 null,
 is_default tinyint(1) default 1 null,
 creator varchar(64) null,
 create_time datetime default CURRENT_TIMESTAMP null,
 updater varchar(64) null,
 update_time datetime default CURRENT_TIMESTAMP null,
 deleted int default 0 null,
 tenant_id int default 0 null
);

create index if not exists idx_create_time
 on labor_mail_config (create_time);

create index if not exists idx_deleted
 on labor_mail_config (deleted);

create index if not exists idx_is_default
 on labor_mail_config (is_default);

create index if not exists idx_tenant_id
 on labor_mail_config (tenant_id);

create table if not exists labor_salary
(
 id bigint auto_increment
 primary key,
 employee_id bigint not null,
 company varchar(100) null,
 position varchar(100) null,
 name varchar(50) null,
 id_number varchar(18) null,
 entry_date date null,
 monthly_salary decimal(10, 2) null,
 overtime_pay decimal(10, 2) null,
 allowance decimal(10, 2) null,
 other_subsidies decimal(10, 2) null,
 deductions decimal(10, 2) null,
 gross_salary decimal(10, 2) null,
 pension_base decimal(10, 2) null,
 other_insurance_base decimal(10, 2) null,
 housing_fund_base decimal(10, 2) null,
 housing_fund decimal(10, 2) null,
 pension_insurance decimal(10, 2) null,
 medical_insurance decimal(10, 2) null,
 unemployment_insurance decimal(10, 2) null,
 total_insurance_deduction decimal(10, 2) null,
 pretax_salary decimal(10, 2) null,
 accumulated_salary decimal(10, 2) null,
 tax_deductions decimal(10, 2) null,
 tax_threshold decimal(10, 2) null,
 taxable_salary decimal(10, 2) null,
 total_tax decimal(10, 2) null,
 paid_tax decimal(10, 2) null,
 current_month_tax decimal(10, 2) null,
 post_tax_adjustment decimal(10, 2) null,
 net_salary decimal(10, 2) null,
 pension_insurance2 decimal(10, 2) null,
 local_pension_supplement decimal(10, 2) null,
 medical_insurance2 decimal(10, 2) null,
 unemployment_insurance2 decimal(10, 2) null,
 work_injury_insurance decimal(10, 2) null,
 maternity_insurance decimal(10, 2) null,
 housing_fund2 decimal(10, 2) null,
 total_insurance decimal(10, 2) null,
 total_labor_cost decimal(10, 2) null,
 bank_card_number varchar(20) null,
 bank_name varchar(50) null,
 operation_fee decimal(10, 2) null,
 vat_and_surcharge decimal(10, 2) null,
 remarks varchar(500) null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 null
);

create index if not exists idx_create_time
 on labor_salary (create_time);

create index if not exists idx_employee_id
 on labor_salary (employee_id);

create index if not exists idx_id_number
 on labor_salary (id_number);

create table if not exists mp_account
(
 id bigint auto_increment
 primary key,
 name varchar(100) null,
 account varchar(100) null,
 app_id varchar(100) null,
 app_secret varchar(100) null,
 url varchar(100) null,
 token varchar(100) null,
 aes_key varchar(300) null,
 qr_code_url varchar(200) null,
 remark varchar(255) null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create table if not exists mp_auto_reply
(
 id bigint auto_increment
 primary key,
 account_id bigint not null,
 app_id varchar(128) not null,
 type tinyint not null,
 request_keyword varchar(255) null,
 request_match tinyint null,
 request_message_type varchar(32) null,
 response_message_type varchar(32) not null,
 response_content varchar(1024) null,
 response_media_id varchar(128) null,
 response_media_url varchar(1024) null,
 response_title varchar(128) null,
 response_description varchar(256) null,
 response_thumb_media_id varchar(128) null,
 response_thumb_media_url varchar(1024) null,
 response_articles varchar(1024) null,
 response_music_url varchar(1024) null,
 response_hq_music_url varchar(1024) null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create table if not exists mp_material
(
 id bigint auto_increment
 primary key,
 account_id bigint not null,
 app_id varchar(128) not null,
 media_id varchar(128) not null,
 type varchar(32) not null,
 permanent bit default 0 not null,
 url varchar(1024) null,
 name varchar(255) null,
 mp_url varchar(1024) null,
 title varchar(255) null,
 introduction varchar(255) null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create table if not exists mp_menu
(
 id bigint auto_increment
 primary key,
 account_id bigint not null,
 app_id varchar(128) not null,
 name varchar(255) null,
 menu_key varchar(255) null,
 parent_id varchar(32) null,
 type varchar(32) default '' not null,
 url varchar(500) null,
 mini_program_app_id varchar(32) null,
 mini_program_page_path varchar(200) null,
 article_id varchar(200) null,
 reply_message_type varchar(32) null,
 reply_content varchar(1024) null,
 reply_media_id varchar(128) null,
 reply_media_url varchar(1024) null,
 reply_title varchar(128) null,
 reply_description varchar(256) null,
 reply_thumb_media_id varchar(128) null,
 reply_thumb_media_url varchar(1024) null,
 reply_articles varchar(1024) null,
 reply_music_url varchar(1024) null,
 reply_hq_music_url varchar(1024) null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create table if not exists mp_message
(
 id bigint auto_increment
 primary key,
 msg_id bigint null,
 account_id bigint not null,
 app_id varchar(128) not null,
 user_id bigint not null,
 openid varchar(100) not null,
 type varchar(32) not null,
 send_from tinyint not null,
 content varchar(1024) null,
 media_id varchar(128) null,
 media_url varchar(1024) null,
 recognition varchar(1024) null,
 format varchar(16) null,
 title varchar(128) null,
 description varchar(256) null,
 thumb_media_id varchar(128) null,
 thumb_media_url varchar(1024) null,
 url varchar(500) null,
 location_x double null,
 location_y double null,
 scale double null,
 label varchar(128) null,
 articles varchar(1024) null,
 music_url varchar(1024) null,
 hq_music_url varchar(1024) null,
 event varchar(64) null,
 event_key varchar(64) null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create table if not exists mp_tag
(
 id bigint auto_increment
 primary key,
 tag_id bigint null,
 name varchar(32) null,
 count int default 0 null,
 account_id bigint not null,
 app_id varchar(128) not null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create table if not exists mp_user
(
 id bigint auto_increment
 primary key,
 openid varchar(100) not null,
 union_id varchar(100) null,
 subscribe_status tinyint not null,
 subscribe_time datetime not null,
 nickname varchar(64) null,
 head_image_url varchar(1024) null,
 unsubscribe_time datetime null,
 language varchar(30) null,
 country varchar(30) null,
 province varchar(30) null,
 city varchar(30) null,
 remark varchar(128) null,
 tag_ids varchar(255) null,
 account_id bigint not null,
 app_id varchar(128) not null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create table if not exists pelegant_job_description
(
 id int auto_increment
 primary key,
 company_id int null,
 job_title varchar(100) null,
 location varchar(100) null,
 summary text null,
 responsibilities json null,
 requirements json null,
 preferred_qualifications json null,
 compensation varchar(100) null,
 employment_type varchar(50) null,
 min_education varchar(50) null,
 required_major varchar(50) null,
 creator varchar(64) null,
 create_time datetime null,
 updater varchar(64) null,
 update_time datetime null,
 deleted int null,
 tenant_id int null
);

create table if not exists pelegant_qa_record
(
 id int auto_increment
 primary key,
 question text not null,
 answer text null,
 user_id int null,
 create_time datetime default CURRENT_TIMESTAMP null,
 updater varchar(64) null,
 update_time datetime default CURRENT_TIMESTAMP null,
 deleted int default 0 null,
 tenant_id int null
);

create index if not exists idx_tenant_id
 on pelegant_qa_record (tenant_id);

create index if not exists idx_user_id
 on pelegant_qa_record (user_id);

create table if not exists pelegant_resume
(
 id int auto_increment
 primary key,
 job_seeker_id int null,
 personal_info text null,
 work_experience text null,
 education text null,
 certifications text null,
 skills text null,
 file_path varchar(255) null,
 creator varchar(64) null,
 create_time datetime null,
 updater varchar(64) null,
 update_time datetime null,
 deleted int null,
 tenant_id int null
);

create table if not exists pelegant_matching_log
(
 id int auto_increment
 primary key,
 resume_id int null,
 job_id int null,
 basic_score float null,
 skills_score float null,
 exp_score float null,
 add_score float null,
 final_score float null,
 create_time datetime default CURRENT_TIMESTAMP null,
 updater varchar(64) null,
 update_time datetime default CURRENT_TIMESTAMP null,
 deleted int null,
 tenant_id int null,
 constraint pelegant_matching_log_ibfk_1
 foreign key (resume_id) references pelegant_resume (id),
 constraint pelegant_matching_log_ibfk_2
 foreign key (job_id) references pelegant_job_description (id)
);

create index if not exists job_id
 on pelegant_matching_log (job_id);

create index if not exists resume_id
 on pelegant_matching_log (resume_id);

create table if not exists recruit_application
(
 id int auto_increment
 primary key,
 user_id int null,
 job_id int null,
 resume_id int null,
 status varchar(50) default 'PENDING' null,
 apply_time datetime null,
 review_time datetime null,
 interview_time datetime null,
 notes text null,
 creator varchar(50) default 'system' null,
 create_time datetime default CURRENT_TIMESTAMP null,
 updater varchar(50) null,
 update_time datetime null,
 deleted tinyint default 0 null,
 tenant_id int default 1 null,
 constraint uk_user_job
 unique (user_id, job_id, deleted)
);

create index if not exists idx_create_time
 on recruit_application (create_time);

create index if not exists idx_job_id
 on recruit_application (job_id);

create index if not exists idx_status
 on recruit_application (status);

create index if not exists idx_user_id
 on recruit_application (user_id);

create table if not exists recruit_binding_attempt
(
 id bigint auto_increment
 primary key,
 user_id int not null,
 company_id int null,
 binding_code varchar(10) not null,
 attempt_result tinyint not null,
 fail_reason varchar(100) null,
 ip_address varchar(50) null,
 device_id varchar(100) null,
 creator varchar(50) default 'system' null,
 create_time timestamp default CURRENT_TIMESTAMP not null
);

create index if not exists idx_device_attempt_time
 on recruit_binding_attempt (device_id, create_time);

create index if not exists idx_ip_attempt_time
 on recruit_binding_attempt (ip_address, create_time);

create index if not exists idx_user_attempt_time
 on recruit_binding_attempt (user_id, create_time);

create table if not exists recruit_company_binding_code
(
 id int auto_increment
 primary key,
 company_id int not null,
 binding_code char(6) not null,
 code_version int default 1 not null,
 status tinyint default 1 null,
 expire_time timestamp null,
 last_used_time timestamp null,
 creator varchar(50) default 'system' null,
 create_time timestamp default CURRENT_TIMESTAMP not null,
 updater varchar(50) null,
 update_time timestamp null,
 deleted tinyint default 0 null,
 tenant_id int default 1 null,
 constraint uk_company_binding
 unique (company_id, deleted)
);

create index if not exists idx_binding_code
 on recruit_company_binding_code (binding_code);

create index if not exists idx_company_id
 on recruit_company_binding_code (company_id);

create table if not exists recruit_company_info
(
 id int auto_increment
 primary key,
 company_name varchar(255) not null,
 established_date varchar(64) null,
 company_intro text null,
 core_advantages text null,
 work_location varchar(255) null,
 resume_email varchar(255) null,
 contact_info varchar(255) null,
 industry varchar(255) null,
 company_size varchar(64) null,
 creator varchar(64) null,
 create_time datetime null,
 updater varchar(64) null,
 update_time datetime null,
 deleted int null,
 tenant_id int null,
 company_products text null,
 founding_team_background text null,
 work_atmosphere text null,
 other_notes text null
);

create table if not exists recruit_company_llm_standardize
(
 id int auto_increment
 primary key,
 company_id int not null,
 analysis_data text not null,
 analysis_version varchar(64) default '1.0' not null,
 analysis_timestamp datetime not null,
 creator varchar(64) null,
 create_time datetime default CURRENT_TIMESTAMP null,
 updater varchar(64) null,
 update_time datetime default CURRENT_TIMESTAMP null,
 deleted int default 0 not null,
 tenant_id int null
);

create index if not exists idx_analysis_timestamp
 on recruit_company_llm_standardize (analysis_timestamp);

create index if not exists idx_company_id
 on recruit_company_llm_standardize (company_id);

create index if not exists idx_deleted
 on recruit_company_llm_standardize (deleted);

create table if not exists recruit_company_resume_matching_log
(
 id int auto_increment
 primary key,
 company_id int not null,
 top_k int not null,
 matching_input_json text null,
 matching_config_json text null,
 company_data_summary_json text null,
 matching_process_json text null,
 matching_results_json text null,
 total_matched int null,
 creator varchar(64) null,
 create_time datetime default CURRENT_TIMESTAMP null,
 updater varchar(64) null,
 update_time datetime default CURRENT_TIMESTAMP null,
 deleted int default 0 null,
 tenant_id int null
);

create index if not exists idx_company_id
 on recruit_company_resume_matching_log (company_id);

create index if not exists idx_create_time
 on recruit_company_resume_matching_log (create_time);

create index if not exists idx_deleted
 on recruit_company_resume_matching_log (deleted);

create table if not exists recruit_favorite
(
 id int auto_increment
 primary key,
 user_id int not null,
 job_id int not null,
 notes text null,
 creator varchar(50) default 'system' null,
 create_time datetime default CURRENT_TIMESTAMP null,
 updater varchar(50) null,
 update_time datetime null,
 deleted tinyint default 0 null,
 tenant_id int default 1 null,
 constraint uk_favorite_user_job
 unique (user_id, job_id, deleted)
);

create index if not exists idx_create_time
 on recruit_favorite (create_time);

create index if not exists idx_job_id
 on recruit_favorite (job_id);

create index if not exists idx_user_id
 on recruit_favorite (user_id);

create table if not exists recruit_job
(
 id int auto_increment
 primary key
);

create table if not exists recruit_job_requirement
(
 id int auto_increment
 primary key,
 position_name varchar(255) not null,
 headcount varchar(64) null,
 salary_range varchar(255) null,
 priority varchar(64) null,
 job_description text null,
 position_type varchar(64) null,
 company_info_id int null,
 work_experience varchar(255) null,
 education_requirement varchar(255) null,
 major_requirement varchar(255) null,
 job_requirements text null,
 job_responsibilities text null,
 other_requirements text null,
 job_highlights text null,
 work_time varchar(255) null,
 publish_status int default 0 null,
 publish_date datetime null,
 wordpress_post_id int null,
 wordpress_post_url varchar(500) null,
 creator varchar(64) null,
 create_time datetime null,
 updater varchar(64) null,
 update_time datetime null,
 deleted int null,
 tenant_id int null,
 work_location varchar(256) null,
 latitude decimal(18, 8) null,
 longitude decimal(18, 8) null,
 application_count int default 0 null,
 view_count int default 0 null,
 work_form varchar(64) null,
 constraint recruit_job_requirement_ibfk_1
 foreign key (company_info_id) references recruit_company_info (id)
);

create index if not exists company_info_id
 on recruit_job_requirement (company_info_id);

create table if not exists recruit_message
(
 id int auto_increment
 primary key,
 user_id int null,
 title varchar(200) null,
 content text null,
 message_type varchar(50) null,
 status tinyint default 0 null,
 related_id int null,
 read_time datetime null,
 creator varchar(50) default 'system' null,
 create_time datetime default CURRENT_TIMESTAMP null,
 updater varchar(50) null,
 update_time datetime null,
 deleted tinyint default 0 null,
 tenant_id int default 1 null
);

create index if not exists idx_create_time
 on recruit_message (create_time);

create index if not exists idx_status
 on recruit_message (status);

create index if not exists idx_user_id
 on recruit_message (user_id);

create table if not exists recruit_resume
(
 id int auto_increment
 primary key,
 name varchar(64) not null,
 gender varchar(10) null,
 birth_date date null,
 applied_position varchar(255) null,
 graduate_school varchar(255) null,
 education_level varchar(64) null,
 major varchar(255) null,
 resume_attachment varchar(255) null,
 phone varchar(20) null,
 email varchar(255) null,
 inviter_id int null,
 creator varchar(64) null,
 create_time datetime default CURRENT_TIMESTAMP null,
 updater varchar(64) null,
 update_time datetime default CURRENT_TIMESTAMP null,
 deleted int default 0 null,
 tenant_id int null,
 graduation_date date null,
 work_experience text null,
 education text null,
 project_experience text null,
 research_achievements text null,
 certifications text null,
 skills text null,
 recruit_user_id int null
);

create index if not exists idx_recruit_resume_deleted
 on recruit_resume (deleted);

create index if not exists idx_recruit_resume_name
 on recruit_resume (name);

create index if not exists idx_recruit_resume_position
 on recruit_resume (applied_position);

create index if not exists idx_recruit_resume_school
 on recruit_resume (graduate_school);

create index if not exists idx_recruit_resume_tenant
 on recruit_resume (tenant_id);

create index if not exists idx_recruit_user_id
 on recruit_resume (recruit_user_id);

create table if not exists recruit_resume_llm_standardize
(
 id int auto_increment
 primary key,
 resume_id int not null,
 analysis_data text not null,
 analysis_version varchar(64) default '1.0' not null,
 analysis_timestamp datetime not null,
 creator varchar(64) null,
 create_time datetime default CURRENT_TIMESTAMP null,
 updater varchar(64) null,
 update_time datetime default CURRENT_TIMESTAMP null,
 deleted int default 0 not null,
 tenant_id int null
);

create index if not exists idx_analysis_timestamp
 on recruit_resume_llm_standardize (analysis_timestamp);

create index if not exists idx_deleted
 on recruit_resume_llm_standardize (deleted);

create index if not exists idx_resume_id
 on recruit_resume_llm_standardize (resume_id);

create table if not exists recruit_user
(
 id int auto_increment
 primary key,
 username varchar(50) null,
 phone varchar(20) null,
 email varchar(100) null,
 avatar varchar(500) null,
 status tinyint default 1 null,
 creator varchar(50) default 'system' null,
 create_time datetime default CURRENT_TIMESTAMP null,
 updater varchar(50) null,
 update_time datetime null,
 deleted tinyint default 0 null,
 tenant_id int default 1 null,
 resume_id int null,
 constraint phone
 unique (phone)
);

create index if not exists idx_resume_id
 on recruit_user (resume_id);

create table if not exists recruit_user_company
(
 id int auto_increment
 primary key,
 user_id int not null,
 company_id int not null,
 role varchar(50) default 'employee' null,
 is_default tinyint(1) default 0 null,
 status tinyint default 1 null,
 creator varchar(50) default 'system' null,
 create_time timestamp default CURRENT_TIMESTAMP not null,
 updater varchar(50) null,
 update_time timestamp null,
 deleted tinyint default 0 null,
 tenant_id int default 1 null,
 constraint uk_user_company
 unique (user_id, company_id, deleted)
);

create index if not exists idx_company_id
 on recruit_user_company (company_id);

create index if not exists idx_user_company_status
 on recruit_user_company (user_id, company_id, status);

create index if not exists idx_user_id
 on recruit_user_company (user_id);

create table if not exists recruit_user_wx
(
 id int auto_increment
 primary key,
 user_id int null,
 openid varchar(100) null,
 unionid varchar(100) null,
 session_key varchar(100) null,
 nickname varchar(100) null,
 avatar_url varchar(500) null,
 country varchar(50) null,
 province varchar(50) null,
 city varchar(50) null,
 gender tinyint null,
 creator varchar(50) default 'system' null,
 create_time datetime default CURRENT_TIMESTAMP null,
 updater varchar(50) null,
 update_time datetime null,
 deleted tinyint default 0 null,
 tenant_id int default 1 null,
 constraint openid
 unique (openid)
);

create index if not exists idx_openid
 on recruit_user_wx (openid);

create index if not exists idx_user_id
 on recruit_user_wx (user_id);

create table if not exists system_dept
(
 id bigint auto_increment
 primary key,
 name varchar(30) default '' not null,
 parent_id bigint default 0 not null,
 sort int default 0 not null,
 leader_user_id bigint null,
 phone varchar(11) null,
 email varchar(50) null,
 status tinyint not null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create table if not exists system_dict_data
(
 id bigint auto_increment
 primary key,
 sort int default 0 not null,
 label varchar(100) default '' not null,
 "value" varchar(100) default '' not null,
 dict_type varchar(100) default '' not null,
 status tinyint default 0 not null,
 color_type varchar(100) default '' null,
 css_class varchar(100) default '' null,
 remark varchar(500) null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null
);

create table if not exists system_dict_type
(
 id bigint auto_increment
 primary key,
 name varchar(100) default '' not null,
 type varchar(100) default '' not null,
 status tinyint default 0 not null,
 remark varchar(500) null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 deleted_time datetime null,
 constraint dict_type
 unique (type)
);

create table if not exists system_login_log
(
 id bigint auto_increment
 primary key,
 log_type bigint not null,
 trace_id varchar(64) default '' not null,
 user_id bigint default 0 not null,
 user_type tinyint default 0 not null,
 username varchar(50) default '' not null,
 result tinyint not null,
 user_ip varchar(50) not null,
 user_agent varchar(512) not null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create table if not exists system_mail_account
(
 id bigint auto_increment
 primary key,
 mail varchar(255) not null,
 username varchar(255) not null,
 password varchar(255) not null,
 host varchar(255) not null,
 port int not null,
 ssl_enable bit default 0 not null,
 starttls_enable bit default 0 not null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null
);

create table if not exists system_mail_log
(
 id bigint auto_increment
 primary key,
 user_id bigint null,
 user_type tinyint null,
 to_mail varchar(255) not null,
 account_id bigint not null,
 from_mail varchar(255) not null,
 template_id bigint not null,
 template_code varchar(63) not null,
 template_nickname varchar(255) null,
 template_title varchar(255) not null,
 template_content varchar(10240) not null,
 template_params varchar(255) not null,
 send_status tinyint default 0 not null,
 send_time datetime null,
 send_message_id varchar(255) null,
 send_exception varchar(4096) null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null
);

create table if not exists system_mail_template
(
 id bigint auto_increment
 primary key,
 name varchar(63) not null,
 code varchar(63) not null,
 account_id bigint not null,
 nickname varchar(255) null,
 title varchar(255) not null,
 content varchar(10240) not null,
 params varchar(255) not null,
 status tinyint not null,
 remark varchar(255) null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null
);

create table if not exists system_menu
(
 id bigint auto_increment
 primary key,
 name varchar(50) not null,
 permission varchar(100) default '' not null,
 type tinyint not null,
 sort int default 0 not null,
 parent_id bigint default 0 not null,
 path varchar(200) default '' null,
 icon varchar(100) default '#' null,
 component varchar(255) null,
 component_name varchar(255) null,
 status tinyint default 0 not null,
 visible bit default TRUE not null,
 keep_alive bit default TRUE not null,
 always_show bit default TRUE not null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null
);

create table if not exists system_notice
(
 id bigint auto_increment
 primary key,
 title varchar(50) not null,
 content text not null,
 type tinyint not null,
 status tinyint default 0 not null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create table if not exists system_notify_message
(
 id bigint auto_increment
 primary key,
 user_id bigint not null,
 user_type tinyint not null,
 template_id bigint not null,
 template_code varchar(64) not null,
 template_nickname varchar(63) not null,
 template_content varchar(1024) not null,
 template_type int not null,
 template_params varchar(255) not null,
 read_status bit not null,
 read_time datetime null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create table if not exists system_notify_template
(
 id bigint auto_increment
 primary key,
 name varchar(63) not null,
 code varchar(64) not null,
 nickname varchar(255) not null,
 content varchar(1024) not null,
 type tinyint not null,
 params varchar(255) null,
 status tinyint not null,
 remark varchar(255) null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null
);

create table if not exists system_oauth2_access_token
(
 id bigint auto_increment
 primary key,
 user_id bigint not null,
 user_type tinyint not null,
 user_info varchar(512) not null,
 access_token varchar(255) not null,
 refresh_token varchar(32) not null,
 client_id varchar(255) not null,
 scopes varchar(255) null,
 expires_time datetime not null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create index if not exists idx_access_token
 on system_oauth2_access_token (access_token);

create index if not exists idx_refresh_token
 on system_oauth2_access_token (refresh_token);

create table if not exists system_oauth2_approve
(
 id bigint auto_increment
 primary key,
 user_id bigint not null,
 user_type tinyint not null,
 client_id varchar(255) not null,
 scope varchar(255) default '' not null,
 approved bit default 0 not null,
 expires_time datetime not null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create table if not exists system_oauth2_client
(
 id bigint auto_increment
 primary key,
 client_id varchar(255) not null,
 secret varchar(255) not null,
 name varchar(255) not null,
 logo varchar(255) not null,
 description varchar(255) null,
 status tinyint not null,
 access_token_validity_seconds int not null,
 refresh_token_validity_seconds int not null,
 redirect_uris varchar(255) not null,
 authorized_grant_types varchar(255) not null,
 scopes varchar(255) null,
 auto_approve_scopes varchar(255) null,
 authorities varchar(255) null,
 resource_ids varchar(255) null,
 additional_information varchar(4096) null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null
);

create table if not exists system_oauth2_code
(
 id bigint auto_increment
 primary key,
 user_id bigint not null,
 user_type tinyint not null,
 code varchar(32) not null,
 client_id varchar(255) not null,
 scopes varchar(255) default '' null,
 expires_time datetime not null,
 redirect_uri varchar(255) null,
 state varchar(255) default '' not null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create table if not exists system_oauth2_refresh_token
(
 id bigint auto_increment
 primary key,
 user_id bigint not null,
 refresh_token varchar(32) not null,
 user_type tinyint not null,
 client_id varchar(255) not null,
 scopes varchar(255) null,
 expires_time datetime not null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create table if not exists system_operate_log
(
 id bigint auto_increment
 primary key,
 trace_id varchar(64) default '' not null,
 user_id bigint not null,
 user_type tinyint default 0 not null,
 type varchar(50) not null,
 sub_type varchar(50) not null,
 biz_id bigint not null,
 action varchar(2000) default '' not null,
 extra varchar(2000) default '' not null,
 request_method varchar(16) default '' null,
 request_url varchar(255) default '' null,
 user_ip varchar(50) null,
 user_agent varchar(200) null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create table if not exists system_post
(
 id bigint auto_increment
 primary key,
 code varchar(64) not null,
 name varchar(50) not null,
 sort int not null,
 status tinyint not null,
 remark varchar(500) null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create table if not exists system_role
(
 id bigint auto_increment
 primary key,
 name varchar(30) not null,
 code varchar(100) not null,
 sort int not null,
 data_scope tinyint default 1 not null,
 data_scope_dept_ids varchar(500) default '' not null,
 status tinyint not null,
 type tinyint not null,
 remark varchar(500) null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create table if not exists system_role_menu
(
 id bigint auto_increment
 primary key,
 role_id bigint not null,
 menu_id bigint not null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create table if not exists system_sms_channel
(
 id bigint auto_increment
 primary key,
 signature varchar(12) not null,
 code varchar(63) not null,
 status tinyint not null,
 remark varchar(255) null,
 api_key varchar(128) not null,
 api_secret varchar(128) null,
 callback_url varchar(255) null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null
);

create table if not exists system_sms_code
(
 id bigint auto_increment
 primary key,
 mobile varchar(11) not null,
 code varchar(6) not null,
 create_ip varchar(15) not null,
 scene tinyint not null,
 today_index tinyint not null,
 used tinyint not null,
 used_time datetime null,
 used_ip varchar(255) null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create index if not exists idx_mobile
 on system_sms_code (mobile);

create table if not exists system_sms_log
(
 id bigint auto_increment
 primary key,
 channel_id bigint not null,
 channel_code varchar(63) not null,
 template_id bigint not null,
 template_code varchar(63) not null,
 template_type tinyint not null,
 template_content varchar(255) not null,
 template_params varchar(255) not null,
 api_template_id varchar(63) not null,
 mobile varchar(11) not null,
 user_id bigint null,
 user_type tinyint null,
 send_status tinyint default 0 not null,
 send_time datetime null,
 api_send_code varchar(63) null,
 api_send_msg varchar(255) null,
 api_request_id varchar(255) null,
 api_serial_no varchar(255) null,
 receive_status tinyint default 0 not null,
 receive_time datetime null,
 api_receive_code varchar(63) null,
 api_receive_msg varchar(255) null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null
);

create table if not exists system_sms_template
(
 id bigint auto_increment
 primary key,
 type tinyint not null,
 status tinyint not null,
 code varchar(63) not null,
 name varchar(63) not null,
 content varchar(255) not null,
 params varchar(255) not null,
 remark varchar(255) null,
 api_template_id varchar(63) not null,
 channel_id bigint not null,
 channel_code varchar(63) not null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null
);

create table if not exists system_social_client
(
 id bigint auto_increment
 primary key,
 name varchar(255) not null,
 social_type tinyint not null,
 user_type tinyint not null,
 client_id varchar(255) not null,
 client_secret varchar(255) not null,
 agent_id varchar(255) null,
 status tinyint not null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create table if not exists system_social_user
(
 id bigint unsigned auto_increment
 primary key,
 type tinyint not null,
 openid varchar(32) not null,
 token varchar(256) null,
 raw_token_info varchar(1024) not null,
 nickname varchar(32) not null,
 avatar varchar(255) null,
 raw_user_info varchar(1024) not null,
 code varchar(256) not null,
 state varchar(256) null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create table if not exists system_social_user_bind
(
 id bigint unsigned auto_increment
 primary key,
 user_id bigint not null,
 user_type tinyint not null,
 social_type tinyint not null,
 social_user_id bigint not null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create table if not exists system_tenant
(
 id bigint auto_increment
 primary key,
 name varchar(30) not null,
 contact_user_id bigint null,
 contact_name varchar(30) not null,
 contact_mobile varchar(500) null,
 status tinyint default 0 not null,
 website varchar(256) default '' null,
 package_id bigint not null,
 expire_time datetime not null,
 account_count int not null,
 creator varchar(64) default '' not null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null
);

create table if not exists system_tenant_package
(
 id bigint auto_increment
 primary key,
 name varchar(30) not null,
 status tinyint default 0 not null,
 remark varchar(256) default '' null,
 menu_ids varchar(4096) not null,
 creator varchar(64) default '' not null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null
);

create table if not exists system_user_post
(
 id bigint auto_increment
 primary key,
 user_id bigint default 0 not null,
 post_id bigint default 0 not null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create table if not exists system_user_role
(
 id bigint auto_increment
 primary key,
 user_id bigint not null,
 role_id bigint not null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP null,
 deleted bit default 0 null,
 tenant_id bigint default 0 not null
);

create table if not exists system_users
(
 id bigint auto_increment
 primary key,
 username varchar(30) not null,
 password varchar(100) default '' not null,
 nickname varchar(30) not null,
 remark varchar(500) null,
 dept_id bigint null,
 post_ids varchar(255) null,
 email varchar(50) default '' null,
 mobile varchar(11) default '' null,
 sex tinyint default 0 null,
 avatar varchar(512) default '' null,
 status tinyint default 0 not null,
 login_ip varchar(50) default '' null,
 login_date datetime null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 password_update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null,
 constraint idx_username
 unique (username, update_time, tenant_id)
);

create table if not exists yudao_demo01_contact
(
 id bigint auto_increment
 primary key,
 name varchar(100) default '' not null,
 sex tinyint(1) not null,
 birthday datetime not null,
 description varchar(255) not null,
 avatar varchar(512) null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create table if not exists yudao_demo02_category
(
 id bigint auto_increment
 primary key,
 name varchar(100) default '' not null,
 parent_id bigint not null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create table if not exists yudao_demo03_course
(
 id bigint auto_increment
 primary key,
 student_id bigint not null,
 name varchar(100) default '' not null,
 score tinyint not null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create table if not exists yudao_demo03_grade
(
 id bigint auto_increment
 primary key,
 student_id bigint not null,
 name varchar(100) default '' not null,
 teacher varchar(255) not null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

create table if not exists yudao_demo03_student
(
 id bigint auto_increment
 primary key,
 name varchar(100) default '' not null,
 sex tinyint not null,
 birthday datetime not null,
 description varchar(255) not null,
 creator varchar(64) default '' null,
 create_time datetime default CURRENT_TIMESTAMP not null,
 updater varchar(64) default '' null,
 update_time datetime default CURRENT_TIMESTAMP not null,
 deleted bit default 0 not null,
 tenant_id bigint default 0 not null
);

SET REFERENTIAL_INTEGRITY TRUE;
